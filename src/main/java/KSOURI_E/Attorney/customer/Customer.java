package KSOURI_E.Attorney.customer;


import KSOURI_E.Attorney.address.Address;
import KSOURI_E.Attorney.appointment.Appointement;
import KSOURI_E.Attorney.attorney.Attorney;
import KSOURI_E.Attorney.court.Court;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String keycloakId;

    private String email;
    private String firstName;
    private String lastName;
    //I have to add here the phone number of the customer
    //private Stirng phoneNumber
    private String phoneNumber;
    @ManyToOne
    @JoinColumn(name = "attorney_id")
    private Attorney attorney;
    @OneToMany(mappedBy = "customer")
    List<Appointement> appointementList;
    @OneToMany(mappedBy = "customer1")
    private List<Court> courtList1;

    @OneToOne
    @JoinColumn(name ="address_id" )
    private Address address;

}