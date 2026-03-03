package tn.esprit.foyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.entities.Etudiant;
import tn.esprit.foyer.services.IEtudiantService;

import java.util.List;
import java.util.Map;

@Tag(name = "Gestion Etudiant")
@RestController
@AllArgsConstructor
@RequestMapping("/etudiant")
public class EtudiantRestController {

    @Autowired
    IEtudiantService etudiantService;

    // http://localhost:8082/foyer/etudiant/retrieve-all-etudiants
    @Operation(description = "Récupérer tous les étudiants de la base de données")
    @GetMapping("/retrieve-all-etudiants")
    public List<Etudiant> getEtudiants() {
        return etudiantService.retrieveAllEtudiants();
    }

    // http://localhost:8082/foyer/etudiant/retrieve-etudiant/1
    @Operation(description = "Récupérer un étudiant par son ID")
    @GetMapping("/retrieve-etudiant/{etudiant-id}")
    public Etudiant retrieveEtudiant(@PathVariable("etudiant-id") Long etId) {
        return etudiantService.retrieveEtudiant(etId);
    }

    // http://localhost:8082/foyer/etudiant/add-etudiant
    @Operation(description = "Ajouter un nouvel étudiant")
    @PostMapping("/add-etudiant")
    public Etudiant addEtudiant(@RequestBody Etudiant e) {
        return etudiantService.addEtudiant(e);
    }

    // http://localhost:8082/foyer/etudiant/remove-etudiant/1
    @Operation(description = "Supprimer un étudiant par son ID")
    @DeleteMapping("/remove-etudiant/{etudiant-id}")
    public void removeEtudiant(@PathVariable("etudiant-id") Long etId) {
        etudiantService.removeEtudiant(etId);
    }

    // http://localhost:8082/foyer/etudiant/modify-etudiant
    @Operation(description = "Modifier un étudiant existant")
    @PutMapping("/modify-etudiant")
    public Etudiant modifyEtudiant(@RequestBody Etudiant e) {
        return etudiantService.modifyEtudiant(e);
    }

    // http://localhost:8082/foyer/etudiant/by-ecole/ESPRIT
    @Operation(description = "Récupérer les étudiants dont l'école = paramètre donné")
    @GetMapping("/by-ecole/{ecole}")
    public List<Etudiant> getEtudiantsByEcole(@PathVariable String ecole) {
        return etudiantService.getEtudiantsByEcole(ecole);
    }

    // http://localhost:8082/foyer/etudiant/nes-apres-2000
    @Operation(description = "Récupérer les étudiants nés après 2000")
    @GetMapping("/nes-apres-2000")
    public List<Etudiant> getEtudiantsNesApres2000() {
        return etudiantService.getEtudiantsNesApres2000();
    }

    // http://localhost:8082/foyer/etudiant/count-by-ecole
    @Operation(description = "Compter le nombre d'étudiants par école (GROUP BY)")
    @GetMapping("/count-by-ecole")
    public List<Map<String, Object>> countEtudiantsByEcole() {
        return etudiantService.countEtudiantsByEcole();
    }

    // http://localhost:8082/foyer/etudiant/by-foyer/1
    @Operation(description = "Récupérer les étudiants ayant réservé dans un foyer donné")
    @GetMapping("/by-foyer/{idFoyer}")
    public List<Etudiant> getEtudiantsByFoyer(@PathVariable Long idFoyer) {
        return etudiantService.getEtudiantsByFoyer(idFoyer);
    }

    // http://localhost:8082/foyer/etudiant/plus-que-moyenne-reservations
    @Operation(description = "Récupérer les étudiants avec plus de réservations que la moyenne")
    @GetMapping("/plus-que-moyenne-reservations")
    public List<Etudiant> getEtudiantsAvecPlusDeReservationsQueMoyenne() {
        return etudiantService.getEtudiantsAvecPlusDeReservationsQueMoyenne();
    }
}
