package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    public Reservation ajouterReservation(Reservation reservation);
    public Reservation modifierReservation(Reservation reservation);
    public Reservation getReservationById(Long id);
    public List<Reservation> getAllReservation();
    public void supprimerReservation(Long id);
    List<Reservation> getReservationsDebutApres(LocalDate date);
    List<Reservation> getReservationsFinAvant(LocalDate date);
    List<Reservation> getReservationsByClient(Long idClient);

}
