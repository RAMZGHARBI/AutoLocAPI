package tn.esprit.autolocapi.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.Equipement;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.EquipementRepository;
import tn.esprit.autolocapi.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
public class IVehiculeServiceImp implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> getAllVehicule() {
        return vehiculeRepository.findAll();
    }

    @Override
    public void supprimerVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = vehiculeRepository.findById(idVehicule).get();
        Equipement e = equipementRepository.findById(idEquipement).get();
        v.getEquipements().add(e);
        return vehiculeRepository.save(v);
    }

    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = vehiculeRepository.findById(idVehicule).get();
        Equipement e = equipementRepository.findById(idEquipement).get();
        v.getEquipements().remove(e);
        return vehiculeRepository.save(v);
    }
    @Override
    public List<Vehicule> getVehiculesByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }
    @Override
    public List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }
    @Override
    public List<Vehicule> getVehiculesByMarqueContenant(String chaine) {
        return vehiculeRepository.findByMarqueContaining(chaine);
    }

    @Override
    public List<Vehicule> getVehiculesByModeleCommencantPar(String chaine) {
        return vehiculeRepository.findByModeleStartingWith(chaine);
    }
    @Override
    public List<Vehicule> getVehiculesTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }
    @Override
    public List<Vehicule> getVehiculesTarifInferieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }
    @Override
    public List<Vehicule> getVehiculesTarifSuperieurOuEgal(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }
    @Override
    public List<Vehicule> getVehiculesByMarqueEtStatut(String marque, StatutVehicule statut) {
        return vehiculeRepository.findByMarqueAndStatut(marque, statut);
    }
    @Override
    public List<Vehicule> getVehiculesByCategorieOuCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2) {
        return vehiculeRepository.findByCategorieOrCategorie(categorie1, categorie2);
    }
    @Override
    public List<Vehicule> getVehiculesByMarqueEtTarifInferieur(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

}
