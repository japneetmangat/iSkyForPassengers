package SE2203b.iSkyWebApp.service;

import SE2203b.iSkyWebApp.domain.Flight;
import SE2203b.iSkyWebApp.repo.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {

    private final FlightRepository repo;

    public FlightService(FlightRepository repo) {
        this.repo = repo;
    }

    public List<Flight> getAllFlights() {
        return repo.findAll();
    }

    public List<Flight> searchByDestination(String destination) {
        if (destination == null || destination.isBlank()) {
            return repo.findAll();
        }
        return repo.findByDestinationContainingIgnoreCase(destination);
    }
}
