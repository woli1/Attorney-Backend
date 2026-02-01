package KSOURI_E.Attorney.customer;

import KSOURI_E.Attorney.address.AddressRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter

public class CustomerUpdateRequest {
    @Email(message = "Invalid email format")
    private String email;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    @Valid
    private AddressRequestDto addressRequestDto;
}
