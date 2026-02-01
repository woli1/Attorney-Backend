package KSOURI_E.Attorney.customer;


import KSOURI_E.Attorney.appointment.AppointementResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Slf4j
//@PreAuthorize("hasRole('CUSTOMER')")

public class CustomerContoller {
    private final CustomerService customerService;

    @PostMapping("/create")
    public ResponseEntity<CustomerResponseDto> createCustomer(@Valid @RequestBody CustomerRequestDto customerRequestDto){
        log.info("Admin creating customer:{}",customerRequestDto.getEmail());
        CustomerResponseDto customerResponseDto=customerService.createCustomer(customerRequestDto);
        return ResponseEntity.ok(customerResponseDto);
        //return new ResponseEntity<>(customerResponseDto, HttpStatus.CREATED);

    }
    @GetMapping ResponseEntity<CustomerResponseDto> getMyProfile(@AuthenticationPrincipal Jwt jwt){
        String keycloakId= jwt.getSubject();
        log.info("Customer fetching my profile :{}",keycloakId);
        CustomerResponseDto customer = customerService.getMyProfile(keycloakId);
        return ResponseEntity.ok(customer);


    }


    @PatchMapping
    public ResponseEntity<CustomerResponseDto> updateMyProfile(@AuthenticationPrincipal Jwt jwt,@Valid @RequestBody CustomerUpdateRequest customerUpdateRequest){
        CustomerResponseDto customerUpdated=customerService.updateMyProfile(jwt.getSubject(),customerUpdateRequest);

        return ResponseEntity.ok(customerUpdated);
    }

    @GetMapping ("/appointmenents")
    public ResponseEntity<List<AppointementResponseDto>> getMyAppointments(@AuthenticationPrincipal Jwt jwt){
        List<AppointementResponseDto> appointments=customerService.getMyAppointments(jwt.getSubject());
        return ResponseEntity.status(HttpStatus.OK).body(appointments);
    }


}
