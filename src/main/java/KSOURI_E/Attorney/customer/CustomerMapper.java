package KSOURI_E.Attorney.customer;


import KSOURI_E.Attorney.address.Address;
import org.springframework.stereotype.Service;

@Service
public class CustomerMapper {

    public Customer mapToCustomerEntity(CustomerRequestDto customerRequestDto, Address address){

        return Customer.builder()
                .firstName(customerRequestDto.getFirstName())
                .lastName(customerRequestDto.getLastName())
                .email(customerRequestDto.getEmail())
                .address(address)
                .build();

    }

    public CustomerResponseDto mapToCustomerResponse(Customer customer){

        return CustomerResponseDto.builder()
                .email(customer.getEmail())
                .lastName(customer.getLastName())
                .firstName(customer.getFirstName())
                .keycloakId(customer.getKeycloakId())

                .city(customer.getAddress().getCity())
                .street(customer.getAddress().getStreet())
                .postalCode(customer.getAddress().getPostalCode())
                .build();


    }


}
