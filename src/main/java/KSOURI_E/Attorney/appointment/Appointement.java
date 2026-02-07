package KSOURI_E.Attorney.appointment;

import KSOURI_E.Attorney.customer.Customer;
import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Appointement {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String subject;
    @Column(nullable = false)
    private LocalTime startTime;
    @Column(nullable = false)
    private LocalTime endTime;

    @Column(nullable = false)
    private LocalDate appointementDate;


    @Column(length = 1000)
    private String comment;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

}
