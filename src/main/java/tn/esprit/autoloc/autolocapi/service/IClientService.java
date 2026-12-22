package tn.esprit.autoloc.autolocapi.service;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.dto.ClientRequestDto;
import tn.esprit.autoloc.autolocapi.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {

    Client ajouterClient(Client client);
    Client modifierClient(Client client);
    List<Client> afficherTousClients();
    Client afficherClientByID(Long id);
    void supprimerClient(Long id);
    ClientResponseDto ajouterClient(ClientRequestDto dto);
    ClientResponseDto getClientById(Long id);
}