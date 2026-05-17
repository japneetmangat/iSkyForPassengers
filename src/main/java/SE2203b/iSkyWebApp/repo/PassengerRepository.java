package SE2203b.iSkyWebApp.repo;

import SE2203b.iSkyWebApp.domain.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {
}
