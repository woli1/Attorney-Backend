package KSOURI_E.Attorney.appointment;


import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public class AppointementResponseDto {

    private Long id;
    private String subject;
    private LocalDateTime stratTime;;
    private LocalDateTime endTime;
    private String customerFirstName;



}
