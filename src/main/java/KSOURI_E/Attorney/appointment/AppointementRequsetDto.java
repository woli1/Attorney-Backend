package KSOURI_E.Attorney.appointment;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

import java.time.LocalTime;

@Getter
@Setter
public class AppointementRequsetDto {
    @NotBlank(message = "Subject is required")
    private String subject;
    @NotBlank(message = "Start time is required")
    private LocalTime startTime;
    @NotBlank(message = "End time is required")
    private LocalTime endTime;
    @NotBlank(message = "Appointement date is required")
    private LocalDate appointementDate;

    private String comment;
}
