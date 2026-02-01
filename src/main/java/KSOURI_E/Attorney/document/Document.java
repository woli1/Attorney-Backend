package KSOURI_E.Attorney.document;


import KSOURI_E.Attorney.court.Court;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Document {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String type;
    private String url;
    private LocalDate uploadedAt;

    @ManyToOne
    @JoinColumn(name = "court_id")
    private Court court;



}
