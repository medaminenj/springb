package tn.esprit.foyer.repositories;

import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.TypeChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {

    // 1. Chambres de type donné (ex: SIMPLE)
    List<Chambre> findByTypeC(TypeChambre typeC);

    // 2. Chambres appartenant à un bloc donné
    List<Chambre> findByBlocIdBloc(Long idBloc);

    // 3. Chambres réservées par un étudiant donné
    @Query("SELECT c FROM Chambre c JOIN c.Reservations r JOIN r.Etudiants e WHERE e.idEtudiant = :idEtudiant")
    List<Chambre> findChambresByEtudiant(@Param("idEtudiant") Long idEtudiant);

    // 4. Chambres situées dans une université donnée
    @Query("SELECT c FROM Chambre c JOIN c.bloc b JOIN b.foyer f JOIN f.universite u WHERE u.idUniversite = :idUniversite")
    List<Chambre> findChambresByUniversite(@Param("idUniversite") Long idUniversite);

    // 5. Compter le nombre de chambres par type (GROUP BY + COUNT)
    @Query("SELECT c.typeC, COUNT(c) FROM Chambre c GROUP BY c.typeC")
    List<Object[]> countChambresByType();

    // 6. Chambres dont le numéro est supérieur à la moyenne (subquery AVG)
    @Query("SELECT c FROM Chambre c WHERE c.numeroChambre > (SELECT AVG(c2.numeroChambre) FROM Chambre c2)")
    List<Chambre> findChambresAboveAverageNumero();
}
