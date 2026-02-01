package KSOURI_E.Attorney.attorney;

import KSOURI_E.Attorney.customer.Customer;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Attorney {
    @Id
    private Long id =1L;
    private String firstName;
    private String email ;
    private String keycloakId;


    @OneToMany(mappedBy = "attorney")
    private List<Customer> customerList;

}
