package tn.esprit.foyer.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.TypeChambre;
import tn.esprit.foyer.services.ChambreService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/chambres")
public class ChambreController {

    private final ChambreService chambreServiceImpl;

    public ChambreController(ChambreService chambreServiceImpl) {
        this.chambreServiceImpl = chambreServiceImpl;
    }

    // POST http://localhost:8089/chambres/ajouterChambre
    @PostMapping("/ajouterChambre")
    public Chambre createChambre(@RequestBody Chambre chambre) {
        return chambreServiceImpl.saveChambre(chambre);
    }

    // DELETE http://localhost:8089/chambres/deleteChambre/1
    @DeleteMapping("/deleteChambre/{id}")
    public void deleteChambre(@PathVariable Long id) {
        chambreServiceImpl.deleteChambre(id);
    }

    // GET http://localhost:8089/chambres/getById/1
    @GetMapping("/getById/{id}")
    public Chambre getChambreById(@PathVariable Long id) {
        return chambreServiceImpl.getChambreById(id);
    }

    // GET http://localhost:8089/chambres/retrieve-all-chambres
    @GetMapping("/retrieve-all-chambres")
    public List<Chambre> getAllChambres() {
        return chambreServiceImpl.getAllChambres();
    }

    // GET http://localhost:8089/chambres/by-type/SIMPLE
    @GetMapping("/by-type/{typeC}")
    public List<Chambre> getChambresByType(@PathVariable TypeChambre typeC) {
        return chambreServiceImpl.getChambresByType(typeC);
    }

    // GET http://localhost:8089/chambres/by-bloc/1
    @GetMapping("/by-bloc/{idBloc}")
    public List<Chambre> getChambresByBloc(@PathVariable Long idBloc) {
        return chambreServiceImpl.getChambresByBloc(idBloc);
    }

    // GET http://localhost:8089/chambres/by-etudiant/1
    @GetMapping("/by-etudiant/{idEtudiant}")
    public List<Chambre> getChambresByEtudiant(@PathVariable Long idEtudiant) {
        return chambreServiceImpl.getChambresByEtudiant(idEtudiant);
    }

    // GET http://localhost:8089/chambres/by-universite/1
    @GetMapping("/by-universite/{idUniversite}")
    public List<Chambre> getChambresByUniversite(@PathVariable Long idUniversite) {
        return chambreServiceImpl.getChambresByUniversite(idUniversite);
    }

    // GET http://localhost:8089/chambres/count-by-type
    @GetMapping("/count-by-type")
    public List<Map<String, Object>> countChambresByType() {
        return chambreServiceImpl.countChambresByType();
    }

    // GET http://localhost:8089/chambres/above-average-numero
    @GetMapping("/above-average-numero")
    public List<Chambre> getChambresAboveAverageNumero() {
        return chambreServiceImpl.getChambresAboveAverageNumero();
    }
}
