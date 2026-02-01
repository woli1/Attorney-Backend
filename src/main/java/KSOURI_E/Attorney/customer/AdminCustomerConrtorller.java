package KSOURI_E.Attorney.customer;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/customers")
@RequiredArgsConstructor
@Slf4j
//@PreAuthorize("hasRole('ADMIN')")
public class AdminCustomerConrtorller {

    private final CustomerService customerService;

    @PostMapping("/create")
    public ResponseEntity<CustomerResponseDto> createCustomer(@Valid @RequestBody CustomerRequestDto customerRequestDto){
        log.info("Admin creating customer:{}",customerRequestDto.getEmail());
        CustomerResponseDto customerResponseDto=customerService.createCustomer(customerRequestDto);
        return ResponseEntity.ok(customerResponseDto);
        //return new ResponseEntity<>(customerResponseDto, HttpStatus.CREATED);

    }

    @GetMapping
    public ResponseEntity<List<CustomerResponseDto>> getAllCustomers(){
        log.info ("Admin fetching all customers LOGS");
        List<CustomerResponseDto> customers=customerService.getAllCustomers();
        //return new ResponseEntity<>(customers, HttpStatus.OK);
        return ResponseEntity.status(HttpStatus.OK).body(customers);

    }

    @GetMapping("/{keycloakId}")
    public ResponseEntity<CustomerResponseDto> getCustomerById(@PathVariable String keycloakId){
        log.info("Admin fetching customer by id:{}",keycloakId);
        CustomerResponseDto customerResponseDto=customerService.getCustomerById(keycloakId);
        return ResponseEntity.ok(customerResponseDto);
    }

    @PutMapping("/{keycloakId}")
    public ResponseEntity<CustomerResponseDto> updateCustomer(@PathVariable String keycoakId,@Valid @RequestBody CustomerUpdateRequest customerUpdateRequest){
        log.info("Admin updating customer by id:{}",keycoakId);
        CustomerResponseDto updatedCustomer = customerService.updateCustomer(keycoakId,customerUpdateRequest);
        return ResponseEntity.ok(updatedCustomer);
    }

    @DeleteMapping("/{keycloakId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable String keycloakId){
        log.info("Admin deleting customer by id:{}",keycloakId);
        customerService.deleteCustomer(keycloakId);
        return ResponseEntity.noContent().build();

    }





}
