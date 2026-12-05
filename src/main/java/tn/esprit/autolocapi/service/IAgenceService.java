package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Agence;

import java.util.List;

public interface IAgenceService {

    public Agence ajouterAgence(Agence agence);
    public Agence modifierAgence(Agence agence);
    public Agence getAgenceById(Long id);
    public List<Agence> getAllAgence();
    public void supprimerAgence(Long id);
    Agence ajouterAgenceEtAffecterVehicules(Agence agence);
    List<Agence> getAgencesByVille(String ville);
    List<Agence> getAgencesByNomSeTerminantPar(String chaine);
    List<Object[]> countVehiculesByAgence();
    

}
