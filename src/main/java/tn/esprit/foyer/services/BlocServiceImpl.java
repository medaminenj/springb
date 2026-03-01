package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Bloc;
import tn.esprit.foyer.repositories.BlocRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlocServiceImpl implements BlocService {

    private final BlocRepository blocRepository;

    public BlocServiceImpl(BlocRepository blocRepository) {
        this.blocRepository = blocRepository;
    }

    @Override
    public List<Bloc> getAllBlocs() {
        return blocRepository.findAll();
    }

    @Override
    public List<Bloc> getBlocsByFoyer(Long idFoyer) {
        return blocRepository.findByFoyerIdFoyer(idFoyer);
    }

    @Override
    public List<Bloc> getBlocsAvecPlusDe10Chambres() {
        return blocRepository.findBlocsAvecPlusDe10Chambres();
    }
}
