package tn.esprit.foyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.entities.Bloc;
import tn.esprit.foyer.services.IBlocService;

import java.util.List;

@Tag(name = "Gestion Bloc")
@RestController
@AllArgsConstructor
@RequestMapping("/bloc")
public class BlocRestController {

    @Autowired
    IBlocService blocService;

    // http://localhost:8082/foyer/bloc/retrieve-all-blocs
    @Operation(description = "Récupérer tous les blocs de la base de données")
    @GetMapping("/retrieve-all-blocs")
    public List<Bloc> getBlocs() {
        return blocService.retrieveAllBlocs();
    }

    // http://localhost:8082/foyer/bloc/retrieve-bloc/1
    @Operation(description = "Récupérer un bloc par son ID")
    @GetMapping("/retrieve-bloc/{bloc-id}")
    public Bloc retrieveBloc(@PathVariable("bloc-id") Long blocId) {
        return blocService.retrieveBloc(blocId);
    }

    // http://localhost:8082/foyer/bloc/add-bloc
    @Operation(description = "Ajouter un nouveau bloc")
    @PostMapping("/add-bloc")
    public Bloc addBloc(@RequestBody Bloc b) {
        return blocService.addBloc(b);
    }

    // http://localhost:8082/foyer/bloc/remove-bloc/1
    @Operation(description = "Supprimer un bloc par son ID")
    @DeleteMapping("/remove-bloc/{bloc-id}")
    public void removeBloc(@PathVariable("bloc-id") Long blocId) {
        blocService.removeBloc(blocId);
    }

    // http://localhost:8082/foyer/bloc/modify-bloc
    @Operation(description = "Modifier un bloc existant")
    @PutMapping("/modify-bloc")
    public Bloc modifyBloc(@RequestBody Bloc b) {
        return blocService.modifyBloc(b);
    }

    // http://localhost:8082/foyer/bloc/by-foyer/1
    @Operation(description = "Récupérer les blocs appartenant à un foyer donné")
    @GetMapping("/by-foyer/{idFoyer}")
    public List<Bloc> getBlocsByFoyer(@PathVariable Long idFoyer) {
        return blocService.getBlocsByFoyer(idFoyer);
    }

    // http://localhost:8082/foyer/bloc/plus-de-10-chambres
    @Operation(description = "Récupérer les blocs ayant plus de 10 chambres (HAVING)")
    @GetMapping("/plus-de-10-chambres")
    public List<Bloc> getBlocsAvecPlusDe10Chambres() {
        return blocService.getBlocsAvecPlusDe10Chambres();
    }
}
