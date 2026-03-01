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
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("idEtudiant")
    private Long idEtudiant;

    @JsonProperty("nomEt")
    private String nomEt;

    @JsonProperty("prenomEt")
    private String prenomEt;

    @JsonProperty("cin")
    private Long cin;

    @JsonProperty("ecole")
    private String ecole;

    @JsonProperty("dateNaissance")
    private Date dateNaissance;

    @ManyToMany(mappedBy = "Etudiants")
    @JsonIgnore
    private List<Reservation> reservations;
}
