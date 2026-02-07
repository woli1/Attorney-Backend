package KSOURI_E.Attorney.customer;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j

public class CurrentUserSerivce {

    private final CustomerRepository customerRepository;


    public Customer getCurrentCustomer(){

        String keyclaokId=getCurrentKeycloakId();

        return customerRepository.findCustomerByKeycloakId(keyclaokId).orElseThrow(()->new IllegalStateException("Customer  not found "));



    }

    private String getCurrentKeycloakId(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if(authentication==null ||!authentication.isAuthenticated()){
            throw new IllegalStateException("User is not authenticated");
        }
        String keycloakId=authentication.getName();

        return keycloakId;

    }


    public UUID getCurrentCustomerId(){
        Customer customer = getCurrentCustomer();
        return customer.getId();
    }




}
