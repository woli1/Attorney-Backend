package KSOURI_E.Attorney.customer;

import KSOURI_E.Attorney.appointment.Appointement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    Optional<Customer> findCustomerByKeycloakId(String keycloakId);
    void deleteByKeycloakId(String keycloakId);

}
