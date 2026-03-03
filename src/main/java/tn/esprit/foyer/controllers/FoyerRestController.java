package tn.esprit.foyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.entities.Foyer;
import tn.esprit.foyer.services.IFoyerService;

import java.util.List;

@Tag(name = "Gestion Foyer")
@RestController
@AllArgsConstructor
@RequestMapping("/foyer")
public class FoyerRestController {

    @Autowired
    IFoyerService foyerService;

    // http://localhost:8082/foyer/foyer/retrieve-all-foyers
    @Operation(description = "Récupérer tous les foyers de la base de données")
    @GetMapping("/retrieve-all-foyers")
    public List<Foyer> getFoyers() {
        return foyerService.retrieveAllFoyers();
    }

    // http://localhost:8082/foyer/foyer/retrieve-foyer/1
    @Operation(description = "Récupérer un foyer par son ID")
    @GetMapping("/retrieve-foyer/{foyer-id}")
    public Foyer retrieveFoyer(@PathVariable("foyer-id") Long foyerId) {
        return foyerService.retrieveFoyer(foyerId);
    }

    // http://localhost:8082/foyer/foyer/add-foyer
    @Operation(description = "Ajouter un nouveau foyer")
    @PostMapping("/add-foyer")
    public Foyer addFoyer(@RequestBody Foyer f) {
        return foyerService.addFoyer(f);
    }

    // http://localhost:8082/foyer/foyer/remove-foyer/1
    @Operation(description = "Supprimer un foyer par son ID")
    @DeleteMapping("/remove-foyer/{foyer-id}")
    public void removeFoyer(@PathVariable("foyer-id") Long foyerId) {
        foyerService.removeFoyer(foyerId);
    }

    // http://localhost:8082/foyer/foyer/modify-foyer
    @Operation(description = "Modifier un foyer existant")
    @PutMapping("/modify-foyer")
    public Foyer modifyFoyer(@RequestBody Foyer f) {
        return foyerService.modifyFoyer(f);
    }

    // http://localhost:8082/foyer/foyer/capacite-sup/500
    @Operation(description = "Récupérer les foyers dont la capacité est supérieure à une valeur donnée")
    @GetMapping("/capacite-sup/{capacite}")
    public List<Foyer> getFoyersCapaciteSup(@PathVariable Long capacite) {
        return foyerService.getFoyersByCapaciteGreaterThan(capacite);
    }
}
