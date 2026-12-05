package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {

    Maintenance ajouterMaintenance(Maintenance maintenance);

    Maintenance modifierMaintenance(Maintenance maintenance);

    List<Maintenance> afficherToutesMaintenances();

    Maintenance afficherMaintenanceByID(Long id);

    void supprimerMaintenance(Long id);
    List<Maintenance> retournerMaintenancesFinEntre(LocalDate d1, LocalDate d2);

}