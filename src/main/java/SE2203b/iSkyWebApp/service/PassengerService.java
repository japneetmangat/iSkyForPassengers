package SE2203b.iSkyWebApp.service;

import SE2203b.iSkyWebApp.domain.Passenger;
import SE2203b.iSkyWebApp.repo.PassengerRepository;
import org.springframework.stereotype.Service;

@Service
public class PassengerService {

    private final PassengerRepository repo;

    public PassengerService(PassengerRepository repo) {
        this.repo = repo;
    }

    public Passenger save(Passenger passenger) {
        return repo.save(passenger);
    }
}
