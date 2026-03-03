package tn.esprit.foyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.entities.Reservation;
import tn.esprit.foyer.services.IReservationService;

import java.util.List;

@Tag(name = "Gestion Reservation")
@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationRestController {

    @Autowired
    IReservationService reservationService;

    // http://localhost:8082/foyer/reservation/retrieve-all-reservations
    @Operation(description = "Récupérer toutes les réservations de la base de données")
    @GetMapping("/retrieve-all-reservations")
    public List<Reservation> getReservations() {
        return reservationService.retrieveAllReservations();
    }

    // http://localhost:8082/foyer/reservation/retrieve-reservation/RES-2026-001
    @Operation(description = "Récupérer une réservation par son ID")
    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") String resId) {
        return reservationService.retrieveReservation(resId);
    }

    // http://localhost:8082/foyer/reservation/add-reservation
    @Operation(description = "Ajouter une nouvelle réservation")
    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation r) {
        return reservationService.addReservation(r);
    }

    // http://localhost:8082/foyer/reservation/remove-reservation/RES-2026-001
    @Operation(description = "Supprimer une réservation par son ID")
    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") String resId) {
        reservationService.removeReservation(resId);
    }

    // http://localhost:8082/foyer/reservation/modify-reservation
    @Operation(description = "Modifier une réservation existante")
    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation r) {
        return reservationService.modifyReservation(r);
    }

    // http://localhost:8082/foyer/reservation/validees
    @Operation(description = "Récupérer les réservations validées")
    @GetMapping("/validees")
    public List<Reservation> getReservationsValidees() {
        return reservationService.getReservationsValidees();
    }

    // http://localhost:8082/foyer/reservation/annee-courante
    @Operation(description = "Récupérer les réservations de l'année courante")
    @GetMapping("/annee-courante")
    public List<Reservation> getReservationsAnneeCourrante() {
        return reservationService.getReservationsAnneeCourrante();
    }
}
