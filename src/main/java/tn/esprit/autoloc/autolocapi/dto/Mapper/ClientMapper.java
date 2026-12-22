package tn.esprit.autoloc.autolocapi.dto.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.dto.ClientRequestDto;
import tn.esprit.autoloc.autolocapi.dto.ClientResponseDto;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    // RequestDto → Entité (pour l'ajout)
    @Mapping(target = "idClient", ignore = true)// ki tbadel l non de attribut existant dans l'entité           // généré par la base
    @Mapping(target = "dateInscription", ignore = true)   // rempli dans le service
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDto dto);

    // Entité → ResponseDto (pour la réponse)
    ClientResponseDto toResponseDto(Client client);
}
