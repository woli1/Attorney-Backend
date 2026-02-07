package KSOURI_E.Attorney.appointment;

import KSOURI_E.Attorney.customer.CurrentUserSerivce;
import KSOURI_E.Attorney.customer.Customer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppointementServiceImp implements AppointementService{

    private static final int APPOINTEMENT_DURATION_MINUTES=45;
    private static final LocalTime BUSINESS_START_TIME=LocalTime.of(9,0);
    private static final LocalTime BUSINESS_END_TIME=LocalTime.of(17,0);
    private static final int MINMUMS_ADVANCE_HOURS=24;
    private final AppointementRepository appointementRepository;
    private final AppointmentMapper appointmentMapper;
    private final CurrentUserSerivce currentUserService;


    @Override
    @Transactional(readOnly= true)
    public List<TimeSlotDto> getAvailableTimeSlots(LocalDate date) {
        validateDate(date);

        List<Appointement>bookedAppointments=appointementRepository.findByAppointementDate(attorneyId,date);

        List<TimeSlotDto> availableTimeSlots=new ArrayList<>();
        LocalTime currentTime=BUSINESS_START_TIME;
        while(currentTime.isBefore(BUSINESS_END_TIME)){
            LocalDateTime slotDateTime= LocalDateTime.of(date,currentTime);
            final LocalTime checkTime=currentTime;
            boolean slotBooked=bookedAppointments.stream().anyMatch(apt->apt.getStartTime().equals(checkTime));
            boolean slotIsTooSoon=slotDateTime.isBefore(LocalDateTime.now().plusHours(MINMUMS_ADVANCE_HOURS));
            if(!slotBooked && !slotIsTooSoon){
                availableTimeSlots.add(TimeSlotDto.builder()
                                .available(true)
                                .startTime(currentTime)
                                .endTime(currentTime.plusMinutes(APPOINTEMENT_DURATION_MINUTES))
                                .date(date)
                        .build());
            }

            currentTime=currentTime.plusMinutes(APPOINTEMENT_DURATION_MINUTES);

        }

        return availableTimeSlots;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isTimeSlotAvailable(LocalDate date, LocalTime startTime) {
        validateDate(date);
        if(startTime.isBefore(BUSINESS_START_TIME) || startTime.isAfter(BUSINESS_END_TIME.minusMinutes(APPOINTEMENT_DURATION_MINUTES))){
            return false;
        }
        LocalDateTime slotDateTime=LocalDateTime.of(date,startTime);
        if(slotDateTime.isBefore(LocalDateTime.now().plusHours(MINMUMS_ADVANCE_HOURS))){
            return false;
        }
        long count=appointementRepository.countByAppointementDateAndStartTime(date,startTime);
        return count==0;

    }

    @Override
    @Transactional
    public AppointementResponseDto createAppointment(AppointementRequsetDto request) {

        validateDate(request.getAppointementDate());
        if(!isTimeSlotAvailable(request.getAppointementDate(),request.getStartTime())){
            throw new IllegalStateException("Selected time slot is not available");
        }

        Customer customer =currentUserService.getCurrentCustomer();

        Appointement appointement=appointmentMapper.mapToAppointmentEntity(request);
        appointement.setCustomer(customer);

        Appointement savedAppointement=appointementRepository.save(appointement);
        return appointmentMapper.mapToAppointmentResponse(savedAppointement);



    }



    @Override
    @Transactional
    public AppointementResponseDto updateAppointment(Long id, AppointementRequsetDto request) {
        Customer customer =currentUserService.getCurrentCustomer();

        Appointement appointement =appointementRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Appointement not found with id:"+id));


        //verify if the customerid of the authenticated user corespond to the one related to that appointement

        if(!appointement.getCustomer().getId().equals(customer.getId())){
            log.warn("Unauthorized update  attempt by customer {} on appointment{}",customer.getId(),id);
            throw new IllegalStateException("you are not authorized to update this appointement");

        }
        validateDate(request.getAppointementDate());

        boolean timeChanged=false;
        timeChanged= !appointement.getAppointementDate().equals(request.getAppointementDate())||!appointement.getStartTime().equals(request.getStartTime());


        if(!timeChanged){
            return appointmentMapper.mapToAppointmentResponse();
        }
        if(timeChanged && !isTimeSlotAvailable(request.getAppointementDate(),request.getStartTime())){
            throw new IllegalStateException("Selected Time slot is not available");
        }
        appointement.setAppointementDate(request.getAppointementDate());
        appointement.setStartTime(request.getStartTime());


        return appointmentMapper.mapToAppointmentResponse(appointement);
    }


    @Override
    @Transactional
    public void cancelAppointment(Long id) {

        Customer customer =currentUserService.getCurrentCustomer();
        Appointement appointement=appointementRepository.findById(id).orElseThrow(()->new IllegalArgumentException("the appointement not found with id:"+id));


        if(!appointement.getCustomer().getId().equals(customer.getId())){
            log.warn("Unauthorized cancel attempt by customer {} on appointement{}",customer.getId(),id);
            throw new IllegalStateException("You are not authorized to cancel this appointement");
        }

        appointementRepository.delete(appointement);


    }

    @Override
    @Transactional(readOnly=true)
    public Page<AppointementResponseDto> getMyAppointments(Pageable pageable) {

        Customer customer =currentUserService.getCurrentCustomer();
        log.info("Fetching appointements for customer {} -Page:{} Size:{}")

    }

    @Override
    public List<AppointementResponseDto> getAttorneyAppointments(Long attorneyId, LocalDate startDate, LocalDate endDate) {
        return List.of();
    }

    @Override
    public AppointementResponseDto getAppointmentById(Long id) {
        return null;
    }

    private void validateDate (LocalDate date){
        if(date.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("Cannot book appointements in the past ");

        }
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        if(dayOfWeek==DayOfWeek.SATURDAY|| dayOfWeek==DayOfWeek.SUNDAY){
            throw new IllegalArgumentException("Cannot book appointments on weekends");

        }

        if (date.isAfter(LocalDate.now().plusMonths(3))){
            throw new IllegalArgumentException("Cannot book appointments more than 3 months in advance");
        }
    }

}
