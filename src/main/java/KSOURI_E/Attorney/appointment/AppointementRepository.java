package KSOURI_E.Attorney.appointment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AppointementRepository extends JpaRepository<Appointement,Long> {

    @Query("SELECT a FROM Appointement a WHERE a.customer.keycloakId = :keycloakId")
    List<Appointement> findAppointmentsByKeycloakId(String keycloakId);

}
