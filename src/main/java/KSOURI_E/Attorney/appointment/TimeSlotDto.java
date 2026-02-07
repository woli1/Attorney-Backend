package KSOURI_E.Attorney.appointment;


import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TimeSlotDto {

    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private boolean available;



}
