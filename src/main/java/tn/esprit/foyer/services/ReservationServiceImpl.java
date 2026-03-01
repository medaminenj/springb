package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Reservation;
import tn.esprit.foyer.repositories.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationServiceImpl(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Override
    public List<Reservation> getReservationsValidees() {
        return reservationRepository.findByEstValide(true);
    }

    @Override
    public List<Reservation> getReservationsAnneeCourrante() {
        return reservationRepository.findReservationsAnneeCourrante();
    }
}
