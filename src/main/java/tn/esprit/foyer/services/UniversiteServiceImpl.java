package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Universite;
import tn.esprit.foyer.repositories.UniversiteRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class UniversiteServiceImpl implements UniversiteService{

    private final UniversiteRepository universiteRepository;

    public UniversiteServiceImpl(UniversiteRepository universiteRepository) {
        this.universiteRepository = universiteRepository;
    }

    @Override
    public Universite saveUniversite(Universite universite) {
        return null;
    }

    @Override
    public void deleteUniversite(Long idUniversite) {

    }

    @Override
    public Universite getUniversiteById(Long idUniversity) {
        return null;
    }

    @Override
    public List<Universite> getAllUniversite() {
        return List.of();
    }
}
