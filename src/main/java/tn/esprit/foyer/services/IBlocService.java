package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Bloc;

import java.util.List;

public interface IBlocService {
    List<Bloc> retrieveAllBlocs();
    Bloc retrieveBloc(Long blocId);
    Bloc addBloc(Bloc b);
    void removeBloc(Long blocId);
    Bloc modifyBloc(Bloc bloc);
    List<Bloc> getBlocsByFoyer(Long idFoyer);
    List<Bloc> getBlocsAvecPlusDe10Chambres();
}
