package tn.esprit.foyer.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Chambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idChambre;

    // JSON key will match exactly "numeroChambre"
    @JsonProperty("numeroChambre")
    private Long numeroChambre;

    // JSON key will match exactly "typeC"
    @Enumerated(EnumType.STRING)
    @JsonProperty("typeC")
    private TypeChambre typeC;

    @ManyToOne
    private Bloc bloc;

    @OneToMany
    private Set<Reservation> Reservations;
}