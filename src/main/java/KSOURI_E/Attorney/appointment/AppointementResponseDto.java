package KSOURI_E.Attorney.appointment;


import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalTime;


@Builder
public class AppointementResponseDto {

    private Long id;
    private String subject;
    private LocalTime stratTime;;
    private LocalTime endTime;
    private LocalDate appointementDate;
    private String comment;
    private String customerFirstName;



}
