package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Reservation;

import java.util.List;

public interface ReservationService {
    List<Reservation> getReservationsValidees();
    List<Reservation> getReservationsAnneeCourrante();
}
