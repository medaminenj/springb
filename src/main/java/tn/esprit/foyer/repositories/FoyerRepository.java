package tn.esprit.foyer.repositories;

import tn.esprit.foyer.entities.Foyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> {

    // Foyers ayant une capacité supérieure à une valeur donnée (ex: 500)
    List<Foyer> findByCapaciteFoyerGreaterThan(Long capacite);
}
