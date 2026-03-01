package tn.esprit.foyer.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.entities.Bloc;
import tn.esprit.foyer.services.BlocService;

import java.util.List;

@RestController
@RequestMapping("/blocs")
public class BlocController {

    private final BlocService blocServiceImpl;

    public BlocController(BlocService blocServiceImpl) {
        this.blocServiceImpl = blocServiceImpl;
    }

    // GET http://localhost:8089/blocs/retrieve-all
    @GetMapping("/retrieve-all")
    public List<Bloc> getAllBlocs() {
        return blocServiceImpl.getAllBlocs();
    }

    // GET http://localhost:8089/blocs/by-foyer/1
    @GetMapping("/by-foyer/{idFoyer}")
    public List<Bloc> getBlocsByFoyer(@PathVariable Long idFoyer) {
        return blocServiceImpl.getBlocsByFoyer(idFoyer);
    }

    // GET http://localhost:8089/blocs/plus-de-10-chambres
    @GetMapping("/plus-de-10-chambres")
    public List<Bloc> getBlocsAvecPlusDe10Chambres() {
        return blocServiceImpl.getBlocsAvecPlusDe10Chambres();
    }
}
