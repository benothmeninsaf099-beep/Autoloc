package tn.esprit.autoloc.autolocapi.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "client")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClient;

    @Column( length = 100)
    private String nom;

    @Column( length = 100)
    private String prenom;

    @Column( length = 150)
    private String email;

    @Column( length = 20)
    private String telephone;

    @Column(length = 50)
    private String numPermis;

    private LocalDate dateInscription;

    @OneToMany(
            mappedBy = "client",
            cascade = CascadeType.PERSIST
    )
    @JsonIgnore
    private List<Reservation> reservations;
}