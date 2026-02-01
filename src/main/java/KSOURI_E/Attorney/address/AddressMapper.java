package KSOURI_E.Attorney.address;

import KSOURI_E.Attorney.customer.Customer;
import org.springframework.stereotype.Service;

@Service
public class AddressMapper {
    public Address mapToAddressEntity(AddressRequestDto addressRequestDto){

        return Address.builder()
                .city(addressRequestDto.getCity())
                .postalCode(addressRequestDto.getPostalCode())
                .street(addressRequestDto.getStreet())
                .build();

    }

}
