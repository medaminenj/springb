package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Foyer;

import java.util.List;

public interface FoyerService {
    List<Foyer> getAllFoyers();
    List<Foyer> getFoyersByCapaciteGreaterThan(Long capacite);
}
