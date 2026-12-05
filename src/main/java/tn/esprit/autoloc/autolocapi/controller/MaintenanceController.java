package tn.esprit.autoloc.autolocapi.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import tn.esprit.autoloc.autolocapi.service.IMaintenanceService;

import java.time.LocalDate;
import java.util.List;
@Tag(name = "Gestion de maintenance", description = "Crud")
@RestController
@AllArgsConstructor
@RequestMapping("/maintenances")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    @GetMapping("/afficher/{id}")
    public Maintenance getMaintenanceById(@PathVariable Long id) {
        return maintenanceService.afficherMaintenanceByID(id);
    }

    @GetMapping("/afficherToutesMaintenances")
    public List<Maintenance> afficherToutesMaintenances() {
        return maintenanceService.afficherToutesMaintenances();
    }

    @PostMapping("/ajouterMaintenance")
    public Maintenance ajouterMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.ajouterMaintenance(maintenance);
    }

    @PutMapping("/modifierMaintenance")
    public Maintenance modifierMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.modifierMaintenance(maintenance);
    }

    @DeleteMapping("/deleteMaintenance/{id}")
    public void supprimerMaintenance(@PathVariable Long id) {
        maintenanceService.supprimerMaintenance(id);
    }
    @GetMapping("/finEntre/{d1}/{d2}")
    public List<Maintenance> finEntre(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate d1,
                                      @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate d2) {
        return maintenanceService.retournerMaintenancesFinEntre(d1, d2);
    }
}