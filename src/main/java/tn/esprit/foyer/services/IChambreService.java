package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.TypeChambre;

import java.util.List;
import java.util.Map;

public interface IChambreService {
    List<Chambre> retrieveAllChambres();
    Chambre retrieveChambre(Long chambreId);
    Chambre addChambre(Chambre c);
    void removeChambre(Long chambreId);
    Chambre modifyChambre(Chambre chambre);
    List<Chambre> getChambresByType(TypeChambre typeC);
    List<Chambre> getChambresByBloc(Long idBloc);
    List<Chambre> getChambresByEtudiant(Long idEtudiant);
    List<Chambre> getChambresByUniversite(Long idUniversite);
    List<Map<String, Object>> countChambresByType();
    List<Chambre> getChambresAboveAverageNumero();
}
