package tn.esprit.autolocapi.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.service.IAgenceService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/agences")
public class AgenceController {

    private final IAgenceService agenceService;

    @PostMapping("/ajouterAgence")
    public Agence ajouterAgence(@Valid @RequestBody Agence agence) {
        return agenceService.ajouterAgence(agence);
    }

    @PutMapping("/modifierAgence")
    public Agence modifierAgence(@Valid @RequestBody Agence agence) {
        return agenceService.modifierAgence(agence);
    }

    @GetMapping("/getAllAgence")
    public List<Agence> getAllAgence() {
        return agenceService.getAllAgence();
    }

    @GetMapping("/recupererAgence/{id}")
    public Agence getAgenceById(@PathVariable Long id) {
        return agenceService.getAgenceById(id);
    }

    @DeleteMapping("/deleteAgenceById/{id}")
    public void supprimerAgenceById(@PathVariable Long id) {
        agenceService.supprimerAgence(id);
    }

    @PostMapping("/ajouterAgenceEtAffecterVehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody Agence agence){
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }
    @GetMapping("/getAgencesByVille/{ville}")
    public List<Agence> getAgencesByVille(@PathVariable String ville) {
        return agenceService.getAgencesByVille(ville);
    }
    @GetMapping("/getAgencesByNomSeTerminantPar/{chaine}")
    public List<Agence> getAgencesByNomSeTerminantPar(@PathVariable String chaine) {
        return agenceService.getAgencesByNomSeTerminantPar(chaine);
    }

    @GetMapping("/countVehiculesByAgence")
    public List<Object[]> countVehiculesByAgence() {
        return agenceService.countVehiculesByAgence();
    }
}
