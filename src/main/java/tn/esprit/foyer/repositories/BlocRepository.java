package tn.esprit.foyer.repositories;

import tn.esprit.foyer.entities.Bloc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {

    // 1. Blocs appartenant à un foyer donné
    List<Bloc> findByFoyerIdFoyer(Long idFoyer);

    // 2. Blocs ayant plus de 10 chambres — HAVING obligatoire (cours slide 20)
    @Query("SELECT b FROM Bloc b JOIN b.chambers c GROUP BY b HAVING COUNT(c) > 10")
    List<Bloc> findBlocsAvecPlusDe10Chambres();
}
