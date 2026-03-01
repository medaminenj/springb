package tn.esprit.foyer.repositories;

import tn.esprit.foyer.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    // 1. Étudiants dont l'école = "ESPRIT"
    List<Etudiant> findByEcole(String ecole);

    // 2. Étudiants nés après 2000 — FUNCTION('YEAR') pour portabilité JPQL (cours slide 25)
    @Query("SELECT e FROM Etudiant e WHERE FUNCTION('YEAR', e.dateNaissance) > 2000")
    List<Etudiant> findEtudiantsNesApres2000();

    // 3. Compter le nombre d'étudiants par école (GROUP BY + COUNT)
    @Query("SELECT e.ecole, COUNT(e) FROM Etudiant e GROUP BY e.ecole")
    List<Object[]> countEtudiantsByEcole();

    // 4. Étudiants ayant réservé une chambre dans un foyer donné
    // Reservation has no 'chambre' attribute — navigate from Chambre side using MEMBER OF
    @Query("SELECT DISTINCT e FROM Etudiant e " +
            "JOIN e.reservations r " +
            "JOIN Chambre c " +
            "JOIN c.bloc b " +
            "JOIN b.foyer f " +
            "WHERE r MEMBER OF c.Reservations " +
            "AND f.idFoyer = :idFoyer")
    List<Etudiant> findEtudiantsByFoyer(@Param("idFoyer") Long idFoyer);

    // 5. Étudiants ayant plus de réservations que la moyenne — SIZE() pour JPQL valide (cours slide 21)
    @Query("SELECT e FROM Etudiant e WHERE SIZE(e.reservations) > " +
            "(SELECT AVG(SIZE(e2.reservations)) FROM Etudiant e2)")
    List<Etudiant> findEtudiantsAvecPlusDeReservationsQueMoyenne();
}