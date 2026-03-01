package tn.esprit.foyer.services;

import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.TypeChambre;
import tn.esprit.foyer.repositories.ChambreRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChambreServiceImpl implements ChambreService {

    private final ChambreRepository chambreRepository;

    public ChambreServiceImpl(ChambreRepository chambreRepository) {
        this.chambreRepository = chambreRepository;
    }

    @Override
    public Chambre saveChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambre(Long idChambre) {
        chambreRepository.deleteById(idChambre);
    }

    @Override
    public Chambre getChambreById(Long idChambre) {
        return chambreRepository.findById(idChambre).get();
    }

    @Override
    public List<Chambre> getAllChambres() {
        return chambreRepository.findAll();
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
