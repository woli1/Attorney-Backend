package KSOURI_E.Attorney.customer;


import KSOURI_E.Attorney.address.AddressRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class CustomerRequestDto {
    @NotBlank(message = "firstName is required")
    @Size(max = 50)
    private String firstName;

    @NotBlank(message = "lastName is required")
    @Size(max = 50)
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank
    @Size(min = 6, max = 100)
    private String password;

    @Valid
    AddressRequestDto addressRequestDto;

}
