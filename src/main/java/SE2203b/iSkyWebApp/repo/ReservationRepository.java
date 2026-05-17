package SE2203b.iSkyWebApp.repo;

import SE2203b.iSkyWebApp.domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
