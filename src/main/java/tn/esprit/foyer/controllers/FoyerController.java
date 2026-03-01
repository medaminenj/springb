package tn.esprit.foyer.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.entities.Foyer;
import tn.esprit.foyer.services.FoyerService;

import java.util.List;

@RestController
@RequestMapping("/foyers")
public class FoyerController {

    private final FoyerService foyerServiceImpl;

    public FoyerController(FoyerService foyerServiceImpl) {
        this.foyerServiceImpl = foyerServiceImpl;
    }

    // GET http://localhost:8089/foyers/retrieve-all
    @GetMapping("/retrieve-all")
    public List<Foyer> getAllFoyers() {
        return foyerServiceImpl.getAllFoyers();
    }

    // GET http://localhost:8089/foyers/capacite-sup/500
    @GetMapping("/capacite-sup/{capacite}")
    public List<Foyer> getFoyersCapaciteSup(@PathVariable Long capacite) {
        return foyerServiceImpl.getFoyersByCapaciteGreaterThan(capacite);
    }
}
