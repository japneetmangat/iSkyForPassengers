package SE2203b.iSkyWebApp.repo;

import SE2203b.iSkyWebApp.domain.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    List<Flight> findByDestinationContainingIgnoreCase(String destination);
}
