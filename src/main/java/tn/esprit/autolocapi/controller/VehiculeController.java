package tn.esprit.autolocapi.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@Valid @RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@Valid @RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping("/getAllVehicule")
    public List<Vehicule> getAllVehicule() {
        return vehiculeService.getAllVehicule();
    }

    @GetMapping("/recupererVehicule/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @DeleteMapping("/deleteVehiculeById/{id}")
    public void supprimerVehiculeById(@PathVariable Long id) {
        vehiculeService.supprimerVehicule(id);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
    @GetMapping("/getVehiculesByMarque/{marque}")
    public List<Vehicule> getVehiculesByMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesByMarque(marque);
    }
    @GetMapping("/getVehiculesByCategorie/{categorie}")
    public List<Vehicule> getVehiculesByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }
    @GetMapping("/getVehiculesByMarqueContenant/{chaine}")
    public List<Vehicule> getVehiculesByMarqueContenant(@PathVariable String chaine) {
        return vehiculeService.getVehiculesByMarqueContenant(chaine);
    }
    @GetMapping("/getVehiculesByModeleCommencantPar/{chaine}")
    public List<Vehicule> getVehiculesByModeleCommencantPar(@PathVariable String chaine) {
        return vehiculeService.getVehiculesByModeleCommencantPar(chaine);
    }
    @GetMapping("/getVehiculesTarifSuperieur/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieur(tarif);
    }
    @GetMapping("/getVehiculesTarifInferieur/{tarif}")
    public List<Vehicule> getVehiculesTarifInferieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifInferieur(tarif);
    }
    @GetMapping("/getVehiculesTarifSuperieurOuEgal/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieurOuEgal(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurOuEgal(tarif);
    }
    @GetMapping("/getVehiculesByMarqueEtStatut/{marque}/{statut}")
    public List<Vehicule> getVehiculesByMarqueEtStatut(@PathVariable String marque, @PathVariable StatutVehicule statut) {
        return vehiculeService.getVehiculesByMarqueEtStatut(marque, statut);
    }
    @GetMapping("/getVehiculesByCategorieOuCategorie/{categorie1}/{categorie2}")
    public List<Vehicule> getVehiculesByCategorieOuCategorie(@PathVariable CategorieVehicule categorie1, @PathVariable CategorieVehicule categorie2) {
        return vehiculeService.getVehiculesByCategorieOuCategorie(categorie1, categorie2);
    }
    @GetMapping("/getVehiculesByMarqueEtTarifInferieur/{marque}/{tarif}")
    public List<Vehicule> getVehiculesByMarqueEtTarifInferieur(@PathVariable String marque, @PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesByMarqueEtTarifInferieur(marque, tarif);
    }

    @GetMapping("/getVehiculesByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}
