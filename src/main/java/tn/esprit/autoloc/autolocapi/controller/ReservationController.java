package tn.esprit.autoloc.autolocapi.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.service.IReservationService;

import java.time.LocalDate;
import java.util.List;
@Tag(name = "Gestion de reservation", description = "Crud")
@RestController
@AllArgsConstructor
@RequestMapping("/reservations")
public class ReservationController {

    private final IReservationService reservationService;

    @GetMapping("/afficher/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.afficherReservationByID(id);
    }

    @GetMapping("/afficherToutesReservations")
    public List<Reservation> afficherToutesReservations() {
        return reservationService.afficherToutesReservations();
    }

    @PostMapping("/ajouterReservation")
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @PutMapping("/modifierReservation")
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @DeleteMapping("/deleteReservation/{id}")
    public void supprimerReservation(@PathVariable Long id) {
        reservationService.supprimerReservation(id);
    }
    @GetMapping("/debutApres/{date}")
    public List<Reservation> debutApres(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date ) {
        return reservationService.retournerReservationsDebutApres(date);
    }

    @GetMapping("/finAvant/{date}")
    public List<Reservation> finAvant(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.retournerReservationsFinAvant(date);
    }
    @GetMapping("/parClient/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }
    @GetMapping("/countParClient")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }
}

