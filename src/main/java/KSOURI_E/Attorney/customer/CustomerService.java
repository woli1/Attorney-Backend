package KSOURI_E.Attorney.customer;

import KSOURI_E.Attorney.appointment.AppointementResponseDto;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    //USER OPERATIONS
    public CustomerResponseDto getMyProfile(String keycloakId);
    public CustomerResponseDto updateMyProfile(String keycloakId,CustomerUpdateRequest customerUpdateRequest);
    public List<AppointementResponseDto> getMyAppointments(String keycloakId);

    //ADMIN(ATTORNEY)OPERATIONS
    public List<CustomerResponseDto> getAllCustomers();
    public CustomerResponseDto getCustomerById(String keycloakId);
    public void deleteCustomer(String keyloakId);
    public CustomerResponseDto updateCustomer(String keycloakId,CustomerUpdateRequest customerUpdateRequest);





    public CustomerResponseDto createCustomer(CustomerRequestDto customerRequestDto);

}
