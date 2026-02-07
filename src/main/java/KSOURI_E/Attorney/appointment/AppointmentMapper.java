package KSOURI_E.Attorney.appointment;


import org.springframework.stereotype.Service;

@Service
public class AppointmentMapper {

    public Appointement mapToAppointmentEntity(AppointementRequsetDto appointmentRequestDto){
        return Appointement.builder()
                .subject(appointmentRequestDto.getSubject())
                .startTime(appointmentRequestDto.getStartTime())
                .endTime(appointmentRequestDto.getEndTime())
                .comment(appointmentRequestDto.getComment())
                .appointementDate(appointmentRequestDto.getAppointementDate())
                .build();
    }

    public AppointementResponseDto mapToAppointmentResponse(Appointement appointment){
        return AppointementResponseDto.builder()
                .id(appointment.getId())
                .subject(appointment.getSubject())
                .stratTime(appointment.getStartTime())
                .endTime(appointment.getEndTime())
                .customerFirstName(appointment.getCustomer().getFirstName())
                .build();
    }



}
