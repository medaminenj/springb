package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Etudiant;

import java.util.List;
import java.util.Map;

public interface EtudiantService {
    List<Etudiant> getAllEtudiants();
    List<Etudiant> getEtudiantsByEcole(String ecole);
    List<Etudiant> getEtudiantsNesApres2000();
    List<Map<String, Object>> countEtudiantsByEcole();
    List<Etudiant> getEtudiantsByFoyer(Long idFoyer);
    List<Etudiant> getEtudiantsAvecPlusDeReservationsQueMoyenne();
}
