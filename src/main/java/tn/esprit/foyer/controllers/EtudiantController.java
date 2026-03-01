package tn.esprit.foyer.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.entities.Etudiant;
import tn.esprit.foyer.services.EtudiantService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    private final EtudiantService etudiantServiceImpl;

    public EtudiantController(EtudiantService etudiantServiceImpl) {
        this.etudiantServiceImpl = etudiantServiceImpl;
    }

    // GET http://localhost:8089/etudiants/retrieve-all
    @GetMapping("/retrieve-all")
    public List<Etudiant> getAllEtudiants() {
        return etudiantServiceImpl.getAllEtudiants();
    }

    // GET http://localhost:8089/etudiants/by-ecole/ESPRIT
    @GetMapping("/by-ecole/{ecole}")
    public List<Etudiant> getEtudiantsByEcole(@PathVariable String ecole) {
        return etudiantServiceImpl.getEtudiantsByEcole(ecole);
    }

    // GET http://localhost:8089/etudiants/nes-apres-2000
    @GetMapping("/nes-apres-2000")
    public List<Etudiant> getEtudiantsNesApres2000() {
        return etudiantServiceImpl.getEtudiantsNesApres2000();
    }

    // GET http://localhost:8089/etudiants/count-by-ecole
    @GetMapping("/count-by-ecole")
    public List<Map<String, Object>> countEtudiantsByEcole() {
        return etudiantServiceImpl.countEtudiantsByEcole();
    }

    // GET http://localhost:8089/etudiants/by-foyer/1
    @GetMapping("/by-foyer/{idFoyer}")
    public List<Etudiant> getEtudiantsByFoyer(@PathVariable Long idFoyer) {
        return etudiantServiceImpl.getEtudiantsByFoyer(idFoyer);
    }

    // GET http://localhost:8089/etudiants/plus-que-moyenne-reservations
    @GetMapping("/plus-que-moyenne-reservations")
    public List<Etudiant> getEtudiantsAvecPlusDeReservationsQueMoyenne() {
        return etudiantServiceImpl.getEtudiantsAvecPlusDeReservationsQueMoyenne();
    }
}
