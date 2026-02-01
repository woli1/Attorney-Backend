package KSOURI_E.Attorney.address;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddressRequestDto {



    @Size(max = 255)
    private String street;


    @Size(max = 100)
    private String city;


    @Size(max = 20)
    private String postalCode;
}
