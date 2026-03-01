package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Bloc;

import java.util.List;

public interface BlocService {
    List<Bloc> getAllBlocs();
    List<Bloc> getBlocsByFoyer(Long idFoyer);
    List<Bloc> getBlocsAvecPlusDe10Chambres();
}
