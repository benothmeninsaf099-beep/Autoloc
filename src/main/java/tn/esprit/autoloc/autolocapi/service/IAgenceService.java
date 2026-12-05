package tn.esprit.autoloc.autolocapi.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Agence;

import java.util.List;

public interface IAgenceService {
    Agence ajouterAgence(Agence agence);
    Agence modifierAgence (Agence agence);
    List<Agence> afficherToutesAgence();
    Agence afficherAgenceByID (Long id);
    void supprimerAgence (Long id);
    Agence ajouterAgenceEtAffecterVehicules(Agence agence);
    List<Agence> retournerAgencesParVille(String ville);
    List<Agence> retournerAgencesNomFinissant(String fin);
}
