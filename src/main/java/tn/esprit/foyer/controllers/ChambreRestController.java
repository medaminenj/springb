package tn.esprit.foyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.TypeChambre;
import tn.esprit.foyer.services.IChambreService;

import java.util.List;
import java.util.Map;

@Tag(name = "Gestion Chambre")
@RestController
@AllArgsConstructor
@RequestMapping("/chambre")
public class ChambreRestController {

    @Autowired
    IChambreService chambreService;

    // http://localhost:8082/foyer/chambre/retrieve-all-chambres
    @Operation(description = "Récupérer toutes les chambres de la base de données")
    @GetMapping("/retrieve-all-chambres")
    public List<Chambre> getChambres() {
        return chambreService.retrieveAllChambres();
    }

    // http://localhost:8082/foyer/chambre/retrieve-chambre/4
    @Operation(description = "Récupérer une chambre par son ID")
    @GetMapping("/retrieve-chambre/{chambre-id}")
    public Chambre retrieveChambre(@PathVariable("chambre-id") Long chId) {
        return chambreService.retrieveChambre(chId);
    }

    // http://localhost:8082/foyer/chambre/add-chambre
    @Operation(description = "Ajouter une nouvelle chambre")
    @PostMapping("/add-chambre")
    public Chambre addChambre(@RequestBody Chambre c) {
        return chambreService.addChambre(c);
    }

    // http://localhost:8082/foyer/chambre/remove-chambre/4
    @Operation(description = "Supprimer une chambre par son ID")
    @DeleteMapping("/remove-chambre/{chambre-id}")
    public void removeChambre(@PathVariable("chambre-id") Long chId) {
        chambreService.removeChambre(chId);
    }

    // http://localhost:8082/foyer/chambre/modify-chambre
    @Operation(description = "Modifier une chambre existante")
    @PutMapping("/modify-chambre")
    public Chambre modifyChambre(@RequestBody Chambre c) {
        return chambreService.modifyChambre(c);
    }

    // http://localhost:8082/foyer/chambre/by-type/SIMPLE
    @Operation(description = "Récupérer les chambres par type (SIMPLE, DOUBLE, TRIPLE)")
    @GetMapping("/by-type/{typeC}")
    public List<Chambre> getChambresByType(@PathVariable TypeChambre typeC) {
        return chambreService.getChambresByType(typeC);
    }

    // http://localhost:8082/foyer/chambre/by-bloc/1
    @Operation(description = "Récupérer les chambres d'un bloc donné")
    @GetMapping("/by-bloc/{idBloc}")
    public List<Chambre> getChambresByBloc(@PathVariable Long idBloc) {
        return chambreService.getChambresByBloc(idBloc);
    }

    // http://localhost:8082/foyer/chambre/by-etudiant/1
    @Operation(description = "Récupérer les chambres réservées par un étudiant donné")
    @GetMapping("/by-etudiant/{idEtudiant}")
    public List<Chambre> getChambresByEtudiant(@PathVariable Long idEtudiant) {
        return chambreService.getChambresByEtudiant(idEtudiant);
    }

    // http://localhost:8082/foyer/chambre/by-universite/1
    @Operation(description = "Récupérer les chambres situées dans une université donnée")
    @GetMapping("/by-universite/{idUniversite}")
    public List<Chambre> getChambresByUniversite(@PathVariable Long idUniversite) {
        return chambreService.getChambresByUniversite(idUniversite);
    }

    // http://localhost:8082/foyer/chambre/count-by-type
    @Operation(description = "Compter le nombre de chambres par type (GROUP BY)")
    @GetMapping("/count-by-type")
    public List<Map<String, Object>> countChambresByType() {
        return chambreService.countChambresByType();
    }

    // http://localhost:8082/foyer/chambre/above-average-numero
    @Operation(description = "Récupérer les chambres dont le numéro est supérieur à la moyenne")
    @GetMapping("/above-average-numero")
    public List<Chambre> getChambresAboveAverageNumero() {
        return chambreService.getChambresAboveAverageNumero();
    }
}
