package SE2203b.iSkyWebApp.service;

import SE2203b.iSkyWebApp.domain.Reservation;
import SE2203b.iSkyWebApp.repo.ReservationRepository;
import org.springframework.stereotype.Service;

@Service
public class ReservationService {

    private final ReservationRepository repo;

    public ReservationService(ReservationRepository repo) {
        this.repo = repo;
    }

    public void save(Reservation reservation) {
        repo.save(reservation);
    }
}
