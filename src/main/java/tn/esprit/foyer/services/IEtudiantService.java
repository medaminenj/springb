package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Etudiant;

import java.util.List;
import java.util.Map;

public interface IEtudiantService {
    List<Etudiant> retrieveAllEtudiants();
    Etudiant retrieveEtudiant(Long etudiantId);
    Etudiant addEtudiant(Etudiant e);
    void removeEtudiant(Long etudiantId);
    Etudiant modifyEtudiant(Etudiant etudiant);
    List<Etudiant> getEtudiantsByEcole(String ecole);
    List<Etudiant> getEtudiantsNesApres2000();
    List<Map<String, Object>> countEtudiantsByEcole();
    List<Etudiant> getEtudiantsByFoyer(Long idFoyer);
    List<Etudiant> getEtudiantsAvecPlusDeReservationsQueMoyenne();
}
