package tn.esprit.foyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.entities.Universite;
import tn.esprit.foyer.services.IUniversiteService;

import java.util.List;

@Tag(name = "Gestion Universite")
@RestController
@AllArgsConstructor
@RequestMapping("/universite")
public class UniversiteRestController {

    @Autowired
    IUniversiteService universiteService;

    // http://localhost:8082/foyer/universite/retrieve-all-universites
    @Operation(description = "Récupérer toutes les universités de la base de données")
    @GetMapping("/retrieve-all-universites")
    public List<Universite> getUniversites() {
        return universiteService.retrieveAllUniversites();
    }

    // http://localhost:8082/foyer/universite/retrieve-universite/1
    @Operation(description = "Récupérer une université par son ID")
    @GetMapping("/retrieve-universite/{universite-id}")
    public Universite retrieveUniversite(@PathVariable("universite-id") Long uniId) {
        return universiteService.retrieveUniversite(uniId);
    }

    // http://localhost:8082/foyer/universite/add-universite
    @Operation(description = "Ajouter une nouvelle université")
    @PostMapping("/add-universite")
    public Universite addUniversite(@RequestBody Universite u) {
        return universiteService.addUniversite(u);
    }

    // http://localhost:8082/foyer/universite/remove-universite/1
    @Operation(description = "Supprimer une université par son ID")
    @DeleteMapping("/remove-universite/{universite-id}")
    public void removeUniversite(@PathVariable("universite-id") Long uniId) {
        universiteService.removeUniversite(uniId);
    }

    // http://localhost:8082/foyer/universite/modify-universite
    @Operation(description = "Modifier une université existante")
    @PutMapping("/modify-universite")
    public Universite modifyUniversite(@RequestBody Universite u) {
        return universiteService.modifyUniversite(u);
    }
}
