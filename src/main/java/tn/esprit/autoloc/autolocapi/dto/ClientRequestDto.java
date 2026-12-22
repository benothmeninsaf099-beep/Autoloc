package tn.esprit.autoloc.autolocapi.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public class ClientRequestDto {

        @NotBlank(message = "Le nom est obligatoire") //annotation indique que le champ et obligatoire
        private String nom;           // spring validator ?

        @NotBlank(message = "Le prénom est obligatoire")
        private String prenom;
        @Email( message = "format email invalide" )
        private String email;       // facultatif
        private String telephone;   // facultatif
    }

