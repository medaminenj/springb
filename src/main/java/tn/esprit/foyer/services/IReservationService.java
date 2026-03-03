package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Reservation;

import java.util.List;

public interface IReservationService {
    List<Reservation> retrieveAllReservations();
    Reservation retrieveReservation(String reservationId);
    Reservation addReservation(Reservation r);
    void removeReservation(String reservationId);
    Reservation modifyReservation(Reservation reservation);
    List<Reservation> getReservationsValidees();
    List<Reservation> getReservationsAnneeCourrante();
}
