package KSOURI_E.Attorney.appointment;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AppointementRequsetDto {
    @NotBlank(message = "Subject is required")
    private String subject;
    @NotBlank(message = "Start time is required")
    private LocalDateTime startTime;
    @NotBlank(message = "End time is required")
    private LocalDateTime endTime;
}
