package tn.esprit.foyer.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Reservation {

    @Id
    @JsonProperty("idReservation")
    private String idReservation;

    @JsonProperty("dateReservation")
    private Date dateReservation;

    @JsonProperty("estValide")
    private boolean estValide;

    @ManyToMany
    @JsonIgnore
    private List<Etudiant> Etudiants;
}
