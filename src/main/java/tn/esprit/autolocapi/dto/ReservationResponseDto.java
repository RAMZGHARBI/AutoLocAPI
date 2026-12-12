package tn.esprit.autolocapi.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autolocapi.domain.StatutReservation;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReservationResponseDto {

    // Réservation
    private Long id;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    // Client
    private String nomClient;
    private String prenomClient;

    // Véhicule
    private String marque;
    private String modele;
    private String immatriculation;
}