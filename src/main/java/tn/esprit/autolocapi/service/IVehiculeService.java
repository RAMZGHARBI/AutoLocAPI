package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    public Vehicule ajouterVehicule(Vehicule vehicule);
    public Vehicule modifierVehicule(Vehicule vehicule);
    public Vehicule getVehiculeById(Long id);
    public List<Vehicule> getAllVehicule();
    public void supprimerVehicule(Long id);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> getVehiculesByMarque(String marque);
    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculesByMarqueContenant(String chaine);
    List<Vehicule> getVehiculesByModeleCommencantPar(String chaine);
    List<Vehicule> getVehiculesTarifSuperieur(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifInferieur(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifSuperieurOuEgal(BigDecimal tarif);
    List<Vehicule> getVehiculesByMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> getVehiculesByCategorieOuCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);
    List<Vehicule> getVehiculesByMarqueEtTarifInferieur(String marque, BigDecimal tarif);
    List<Vehicule> getVehiculesByAgence(Long idAgence);

}
