package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    Vehicule ajouterVehicule(Vehicule vehicule);

    Vehicule modifierVehicule(Vehicule vehicule);

    List<Vehicule> afficherTousVehicules();

    Vehicule afficherVehiculeByID(Long id);

    void supprimerVehicule(Long id);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> retournerVehiculeParMarque(String marque);
    List<Vehicule> retournerVehiculesParCategorie(CategorieVehicule c);
    List<Vehicule> retournerVehiculesDisponibles();
    List<Vehicule> retournerParMarqueContenant(String chaine);
    List<Vehicule> retournerParModeleCommencant(String debut);
    List<Vehicule> retournerTarifSuperieur(BigDecimal tarif);
    List<Vehicule> retournerTarifInferieur(BigDecimal tarif);
    List<Vehicule> retournerTarifSuperieurOuEgal(BigDecimal tarif);
    List<Vehicule> retournerParMarqueEtDisponible(String marque);
    List<Vehicule> retournerSuvOuBerline();
    List<Vehicule> retournerParMarqueEtTarifInferieur(String marque, BigDecimal tarif);
    List<Vehicule> retournerDisponiblesTriesTarifAsc();
    List<Vehicule> retournerTriesTarifDesc();
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();

}