package KSOURI_E.Attorney.customer;

import KSOURI_E.Attorney.address.Address;
import KSOURI_E.Attorney.address.AddressMapper;
import KSOURI_E.Attorney.address.AddressRepository;
import KSOURI_E.Attorney.appointment.AppointementRepository;
import KSOURI_E.Attorney.appointment.AppointementResponseDto;
import KSOURI_E.Attorney.appointment.AppointmentMapper;
import KSOURI_E.Attorney.keycloak.ClientAdminService;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService{

    private final CustomerMapper customerMapper;
    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;
    private final ClientAdminService clientAdminService;
    private final AddressMapper addressMapper;
    private final AppointementRepository appointementRepository;
    private final AppointmentMapper appointmentMapper;



    @Override
    @Transactional
    public CustomerResponseDto createCustomer(CustomerRequestDto customerRequestDto) {
        if(customerRequestDto.getPassword()==null|| customerRequestDto.getPassword().isBlank()){
            throw new RuntimeException("Password is required for customer creation");
        }
        String keycloakId=clientAdminService.createUser(customerRequestDto.getFirstName(),customerRequestDto.getLastName(),customerRequestDto.getEmail(),customerRequestDto.getEmail(),customerRequestDto.getPassword(),"CUSTOMER");


        Address address =addressMapper.mapToAddressEntity(customerRequestDto.getAddressRequestDto());
        addressRepository.save(address);

        Customer customer =customerMapper.mapToCustomerEntity(customerRequestDto,address);
        customer.setKeycloakId(keycloakId);

        customerRepository.save(customer);



        return customerMapper.mapToCustomerResponse(customer);
    }

    @Transactional(readOnly = true)
    @Override
    public List<CustomerResponseDto> getAllCustomers() {
        return customerRepository.findAll().stream().map(customerMapper::mapToCustomerResponse).collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    @Override
    public CustomerResponseDto getCustomerById(String keyloakId) {
        log.info("Admin fetching all customers LOGS");
        Customer customer=customerRepository.findCustomerByKeycloakId(keyloakId).orElseThrow(()->  new RuntimeException("customer not found "+keyloakId));
        return customerMapper.mapToCustomerResponse(customer);
    }

    @Transactional
    @Override
    public void deleteCustomer(String keycloakId) {
        Customer customer = customerRepository.findCustomerByKeycloakId(keycloakId)
                .orElseThrow(() -> new RuntimeException("Customer not found: " + keycloakId));
        clientAdminService.deleteUserById(customer.getKeycloakId());
        customerRepository.deleteByKeycloakId(keycloakId);
        log.info("Deleted customer: {}", keycloakId);

    }

    @Transactional
    @Override
    public CustomerResponseDto updateCustomer(String keyclaokId,CustomerUpdateRequest customerUpdateRequest){
        Customer existingCustomer=customerRepository.findCustomerByKeycloakId(keyclaokId).orElseThrow(()-> new RuntimeException("customer not found"+keyclaokId));

        if(customerUpdateRequest.getFirstName()!=null && !customerUpdateRequest.getFirstName().isBlank()){
            existingCustomer.setFirstName(customerUpdateRequest.getFirstName());
        }
        if(customerUpdateRequest.getLastName()!=null && !customerUpdateRequest.getLastName().isBlank()){
            existingCustomer.setLastName(customerUpdateRequest.getLastName());
        }
        if(customerUpdateRequest.getEmail()!=null && !customerUpdateRequest.getEmail().isBlank()){
            existingCustomer.setEmail(customerUpdateRequest.getEmail());
        }

        if(customerUpdateRequest.getAddressRequestDto()!=null){
            Address address = existingCustomer.getAddress();
            if(address==null){
                address=addressMapper.mapToAddressEntity(customerUpdateRequest.getAddressRequestDto());
                addressRepository.save(address);
                existingCustomer.setAddress(address);
            }
            else{
                if(customerUpdateRequest.getAddressRequestDto().getCity()!=null && !customerUpdateRequest.getAddressRequestDto().getCity().isBlank()){
                    address.setCity(customerUpdateRequest.getAddressRequestDto().getCity());
                }
                if(customerUpdateRequest.getAddressRequestDto().getStreet()!=null && !customerUpdateRequest.getAddressRequestDto().getStreet().isBlank()){
                    address.setStreet(customerUpdateRequest.getAddressRequestDto().getStreet());
                }
                if(customerUpdateRequest.getAddressRequestDto().getPostalCode()!=null && !customerUpdateRequest.getAddressRequestDto().getPostalCode().isBlank()) {
                    address.setPostalCode(customerUpdateRequest.getAddressRequestDto().getPostalCode());
                }
            }
            clientAdminService.updateUser(existingCustomer.getKeycloakId(),existingCustomer.getEmail(),existingCustomer.getFirstName(),existingCustomer.getLastName());





        }

        return customerMapper.mapToCustomerResponse(existingCustomer);

    }
    @Transactional(readOnly = true)
    @Override
    public CustomerResponseDto getMyProfile(String keycloakId) {
        log.info("User fetching own profile {}LOGS",keycloakId);
        Customer customer=customerRepository.findCustomerByKeycloakId(keycloakId).orElseThrow(()->new RuntimeException("customer don't exist with id:"+keycloakId));
        log.info("customer{}",customer.getEmail());
        log.info("customer {}",customerMapper.mapToCustomerResponse(customer));
        return customerMapper.mapToCustomerResponse(customer);
    }
    @Transactional
    @Override
    public CustomerResponseDto updateMyProfile(String keycloakId, CustomerUpdateRequest customerUpdateRequest) {
        return updateCustomer(keycloakId,customerUpdateRequest);
    }

    @Transactional(readOnly = true)
    @Override
    public List<AppointementResponseDto> getMyAppointments(String keycloakId) {
        return appointementRepository.findAppointmentsByKeycloakId(keycloakId).stream().map(appointmentMapper::mapToAppointmentResponse).toList();
    }






}
