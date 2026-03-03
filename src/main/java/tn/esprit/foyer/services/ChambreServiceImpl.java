package tn.esprit.foyer.services;

import org.springframework.beans.factory.annotation.Autowired;
import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.TypeChambre;
import tn.esprit.foyer.repositories.ChambreRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class ChambreServiceImpl implements IChambreService {

    @Autowired
    ChambreRepository chambreRepository;

    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre retrieveChambre(Long chambreId) {
        return chambreRepository.findById(chambreId).get();
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public void removeChambre(Long chambreId) {
        chambreRepository.deleteById(chambreId);
    }

    @Override
    public Chambre modifyChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> getChambresByType(TypeChambre typeC) {
        return chambreRepository.findByTypeC(typeC);
    }

    @Override
    public List<Chambre> getChambresByBloc(Long idBloc) {
        return chambreRepository.findByBlocIdBloc(idBloc);
    }

    @Override
    public List<Chambre> getChambresByEtudiant(Long idEtudiant) {
        return chambreRepository.findChambresByEtudiant(idEtudiant);
    }

    @Override
    public List<Chambre> getChambresByUniversite(Long idUniversite) {
        return chambreRepository.findChambresByUniversite(idUniversite);
    }

    @Override
    public List<Map<String, Object>> countChambresByType() {
        List<Object[]> results = chambreRepository.countChambresByType();
        List<Map<String, Object>> response = new ArrayList<>();
        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("type", row[0]);
            map.put("count", row[1]);
            response.add(map);
        }
        return response;
    }

    @Override
    public List<Chambre> getChambresAboveAverageNumero() {
        return chambreRepository.findChambresAboveAverageNumero();
    }
}
