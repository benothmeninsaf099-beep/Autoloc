package tn.esprit.autoloc.autolocapi.repository;

import ch.qos.logback.core.status.StatusBase;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

 @Repository
 public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
   // Partie I – Recherches simples
   List<Vehicule> findByMarque(String marque);                                  // N°1
   List<Vehicule> findByCategorie(CategorieVehicule categorie);                 // N°2
   List<Vehicule> findByStatut(StatutVehicule statut);                          // N°3

   // Partie II – Recherches partielles
   List<Vehicule> findByMarqueContaining(String chaine);                        // N°5
   List<Vehicule> findByModeleStartingWith(String debut);                       // N°6

   // Partie III – Comparaisons numériques
   List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);           // N°8
   List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);              // N°9
   List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);      // N°10

   // Partie IV – Combinaison de critères
   List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);                  // N°11
   List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2);       // N°12
   List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);      // N°13

   // Partie VI – Tri
   List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut); // N°17
   List<Vehicule> findAllByOrderByTarifJournalierDesc();

   @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
   List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
   @Query("SELECT a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
   List<Object[]> countVehiculesByAgence();

// N°18
}