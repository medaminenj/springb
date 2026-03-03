package tn.esprit.foyer.services;

import org.springframework.beans.factory.annotation.Autowired;
import tn.esprit.foyer.entities.Reservation;
import tn.esprit.foyer.repositories.ReservationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    @Autowired
    ReservationRepository reservationRepository;

    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation retrieveReservation(String reservationId) {
        return reservationRepository.findById(reservationId).get();
    }

    @Override
    public Reservation addReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public void removeReservation(String reservationId) {
        reservationRepository.deleteById(reservationId);
    }

    @Override
    public Reservation modifyReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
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
