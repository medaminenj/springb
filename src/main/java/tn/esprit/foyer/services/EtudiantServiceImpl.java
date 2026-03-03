package tn.esprit.foyer.services;

import org.springframework.beans.factory.annotation.Autowired;
import tn.esprit.foyer.entities.Etudiant;
import tn.esprit.foyer.repositories.EtudiantRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class EtudiantServiceImpl implements IEtudiantService {

    @Autowired
    EtudiantRepository etudiantRepository;

    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant retrieveEtudiant(Long etudiantId) {
        return etudiantRepository.findById(etudiantId).get();
    }

    @Override
    public Etudiant addEtudiant(Etudiant e) {
        return etudiantRepository.save(e);
    }

    @Override
    public void removeEtudiant(Long etudiantId) {
        etudiantRepository.deleteById(etudiantId);
    }

    @Override
    public Etudiant modifyEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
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
