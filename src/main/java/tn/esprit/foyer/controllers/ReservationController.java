package tn.esprit.foyer.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.entities.Reservation;
import tn.esprit.foyer.services.ReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationServiceImpl;

    public ReservationController(ReservationService reservationServiceImpl) {
        this.reservationServiceImpl = reservationServiceImpl;
    }

    // GET http://localhost:8089/reservations/validees
    @GetMapping("/validees")
    public List<Reservation> getReservationsValidees() {
        return reservationServiceImpl.getReservationsValidees();
    }

    // GET http://localhost:8089/reservations/annee-courante
    @GetMapping("/annee-courante")
    public List<Reservation> getReservationsAnneeCourrante() {
        return reservationServiceImpl.getReservationsAnneeCourrante();
    }
}
