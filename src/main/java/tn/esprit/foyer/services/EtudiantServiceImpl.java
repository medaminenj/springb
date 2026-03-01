package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Etudiant;
import tn.esprit.foyer.repositories.EtudiantRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EtudiantServiceImpl implements EtudiantService {

    private final EtudiantRepository etudiantRepository;

    public EtudiantServiceImpl(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    @Override
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public List<Etudiant> getEtudiantsByEcole(String ecole) {
        return etudiantRepository.findByEcole(ecole);
    }

    @Override
    public List<Etudiant> getEtudiantsNesApres2000() {
        return etudiantRepository.findEtudiantsNesApres2000();
    }

    @Override
    public List<Map<String, Object>> countEtudiantsByEcole() {
        List<Object[]> results = etudiantRepository.countEtudiantsByEcole();
        List<Map<String, Object>> response = new ArrayList<>();
        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("ecole", row[0]);
            map.put("count", row[1]);
            response.add(map);
        }
        return response;
    }

    @Override
    public List<Etudiant> getEtudiantsByFoyer(Long idFoyer) {
        return etudiantRepository.findEtudiantsByFoyer(idFoyer);
    }

    @Override
    public List<Etudiant> getEtudiantsAvecPlusDeReservationsQueMoyenne() {
        return etudiantRepository.findEtudiantsAvecPlusDeReservationsQueMoyenne();
    }
}
