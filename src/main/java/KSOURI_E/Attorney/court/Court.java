package KSOURI_E.Attorney.court;


import KSOURI_E.Attorney.customer.Customer;
import KSOURI_E.Attorney.document.Document;
import KSOURI_E.Attorney.enums.CourtStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
public class Court {

    @Id
    private Long id;
    private String title;
    private String description;
    private LocalDate startDate;
    @Enumerated(EnumType.STRING)
    private CourtStatus status;

    @ManyToOne
    @JoinColumn(name="customer1_id")
    Customer customer1;

    @OneToMany(mappedBy = "court")
    List<Document> documentList;




}
