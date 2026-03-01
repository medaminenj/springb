package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.TypeChambre;

import java.util.List;
import java.util.Map;

public interface ChambreService {
    Chambre saveChambre(Chambre chambre);
    void deleteChambre(Long idChambre);
    Chambre getChambreById(Long idChambre);
    List<Chambre> getAllChambres();
    List<Chambre> getChambresByType(TypeChambre typeC);
    List<Chambre> getChambresByBloc(Long idBloc);
    List<Chambre> getChambresByEtudiant(Long idEtudiant);
    List<Chambre> getChambresByUniversite(Long idUniversite);
    List<Map<String, Object>> countChambresByType();
    List<Chambre> getChambresAboveAverageNumero();
}
