
package tn.esprit.autoloc.autolocapi.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import tn.esprit.autoloc.autolocapi.repository.MaintenanceRepository;

import java.time.LocalDate;
import java.util.List;

@Service

@AllArgsConstructor
public class IMaintenanaceServiceimp implements IMaintenanceService {

    private final MaintenanceRepository maintenanceRepository;

    @Override
    public Maintenance ajouterMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance modifierMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public List<Maintenance> afficherToutesMaintenances() {
        return maintenanceRepository.findAll();
    }

    @Override
    public Maintenance afficherMaintenanceByID(Long id) {
        return maintenanceRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerMaintenance(Long id) {
        maintenanceRepository.deleteById(id);
    }
    @Override
    public List<Maintenance> retournerMaintenancesFinEntre(LocalDate d1, LocalDate d2) {
        return maintenanceRepository.findByDateFinBetween(d1, d2); }
}
