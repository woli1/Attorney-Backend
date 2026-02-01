package KSOURI_E.Attorney.customer;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CustomerResponseDto {
    private String keycloakId;
    private String firstName;
    private String lastName;
    private String email;
    private String postalCode;
    private String street;
    private String city;
}
