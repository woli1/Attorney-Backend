package KSOURI_E.Attorney.appointment;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointementService {
    //get available time slots for our attorneys
List <TimeSlotDto> getAvailableTimeSlots(Long attorneyId,LocalDate  date);
//verify if the a specific time slot is stiil available just before creating the appointement to prevent double-booking
    boolean isTimeSlotAvailable(LocalDate date, LocalTime startTime);
AppointementResponseDto createAppointment(AppointementRequsetDto request);
AppointementResponseDto updateAppointment(Long id, AppointementRequsetDto request);
void cancelAppointment(Long id);


    // User appointments
    List<AppointementResponseDto> getMyAppointments();
    List<AppointementResponseDto> getAttorneyAppointments(Long attorneyId, LocalDate startDate, LocalDate endDate);
    AppointementResponseDto getAppointmentById(Long id);

}
