package tn.esprit.autolocapi.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.AgenceRepository;
import tn.esprit.autolocapi.repository.VehiculeRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@AllArgsConstructor
public class IAgenceServiceImp implements IAgenceService {

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence getAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Agence> getAllAgence() {
        return agenceRepository.findAll();
    }

    @Override
    public void supprimerAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        Agence a = agenceRepository.save(agence);
        for (Vehicule v : agence.getVehicules()) {
            v.setAgence(a);
            vehiculeRepository.save(v);
        }
        return a;
    }
    @Override
    public List<Agence> getAgencesByVille(String ville) {
        return agenceRepository.findByVille(ville);
    }
    @Override
    public List<Agence> getAgencesByNomSeTerminantPar(String chaine) {
        return agenceRepository.findByNomEndingWith(chaine);
    }

    @Override
    public List<Object[]> countVehiculesByAgence() {
        return agenceRepository.countVehiculesByAgence();
    }


    @Scheduled(fixedDelay = 2, timeUnit = TimeUnit.MINUTES)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        log.info("Suivi des agences : {} agences enregistrées - Date : {}", agences.size(), date);
    }
}
