package tn.esprit.foyer.repositories;

import tn.esprit.foyer.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {

    // 1. Réservations validées
    List<Reservation> findByEstValide(boolean estValide);

    // 2. Réservations de l'année courante — FUNCTION('YEAR') pour portabilité JPQL (cours slide 25)
    @Query("SELECT r FROM Reservation r WHERE FUNCTION('YEAR', r.dateReservation) = FUNCTION('YEAR', CURRENT_DATE)")
    List<Reservation> findReservationsAnneeCourrante();
}
