package tn.esprit.autoloc.autolocapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;
@Tag(name = "Gestion de vehicule", description = "Crud")

@RestController
@AllArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping("/afficher/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.afficherVehiculeByID(id);
    }

    @GetMapping("/afficherTousVehicules")
    public List<Vehicule> afficherTousVehicules() {
        return vehiculeService.afficherTousVehicules();
    }
@Operation(summary = "ajouter un contrat")
    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @DeleteMapping("/deleteVehicule/{id}")
    public void supprimerVehicule(@PathVariable Long id) {
        vehiculeService.supprimerVehicule(id);
    }
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // Partie I
    @GetMapping("/afficherParMarque/{b}")
    public List<Vehicule> afficherVehiculesMarque(@PathVariable String b) {
        return vehiculeService.retournerVehiculeParMarque(b); }

    @GetMapping("/afficherParCategorie/{c}")
    public List<Vehicule> afficherParCategorie(@PathVariable CategorieVehicule c) {
        return vehiculeService.retournerVehiculesParCategorie(c); }

    @GetMapping("/afficherDisponibles")
    public List<Vehicule> afficherDisponibles() {
        return vehiculeService.retournerVehiculesDisponibles(); }

    // Partie II
    @GetMapping("/marqueContient/{chaine}")
    public List<Vehicule> marqueContient(@PathVariable String chaine) {
        return vehiculeService.retournerParMarqueContenant(chaine); }

    @GetMapping("/modeleCommencePar/{debut}")
    public List<Vehicule> modeleCommencePar(@PathVariable String debut) {
        return vehiculeService.retournerParModeleCommencant(debut); }

    // Partie III
    @GetMapping("/tarifSuperieur/{t}")
    public List<Vehicule> tarifSuperieur(@PathVariable BigDecimal t) {
        return vehiculeService.retournerTarifSuperieur(t); }

    @GetMapping("/tarifInferieur/{t}")
    public List<Vehicule> tarifInferieur(@PathVariable BigDecimal t) {
        return vehiculeService.retournerTarifInferieur(t); }

    @GetMapping("/tarifSuperieurOuEgal/{t}")
    public List<Vehicule> tarifSuperieurOuEgal(@PathVariable BigDecimal t) {
        return vehiculeService.retournerTarifSuperieurOuEgal(t); }

    // Partie IV
    @GetMapping("/marqueEtDisponible/{marque}")
    public List<Vehicule> marqueEtDisponible(@PathVariable String marque) {
        return vehiculeService.retournerParMarqueEtDisponible(marque); }

    @GetMapping("/suvOuBerline")
    public List<Vehicule> suvOuBerline() {
        return vehiculeService.retournerSuvOuBerline(); }

    @GetMapping("/marqueEtTarifInferieur/{marque}/{t}")
    public List<Vehicule> marqueEtTarifInferieur(@PathVariable String marque, @PathVariable BigDecimal t) {
        return vehiculeService.retournerParMarqueEtTarifInferieur(marque, t); }

    // Partie VI
    @GetMapping("/disponiblesTriesTarifAsc")
    public List<Vehicule> disponiblesTriesTarifAsc() {
        return vehiculeService.retournerDisponiblesTriesTarifAsc(); }

    @GetMapping("/triesTarifDesc")
    public List<Vehicule> triesTarifDesc() {
        return vehiculeService.retournerTriesTarifDesc(); }
    @GetMapping("/parAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
    @GetMapping("/countParAgence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}