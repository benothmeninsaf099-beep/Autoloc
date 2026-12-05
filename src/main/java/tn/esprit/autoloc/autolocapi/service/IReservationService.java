package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    Reservation ajouterReservation(Reservation reservation);

    Reservation modifierReservation(Reservation reservation);

    List<Reservation> afficherToutesReservations();

    Reservation afficherReservationByID(Long id);

    void supprimerReservation(Long id);
    List<Reservation> retournerReservationsDebutApres(LocalDate date);
    List<Reservation> retournerReservationsFinAvant(LocalDate date);
    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countReservationsByClient();
}