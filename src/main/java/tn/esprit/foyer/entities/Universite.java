package tn.esprit.foyer.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Universite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("idUniversite")
    private Long idUniversite;

    @JsonProperty("nomUniversite")
    private String nomUniversite;

    @JsonProperty("adresse")
    private String adresse;

    @OneToOne
    @JsonIgnore
    private Foyer foyer;
}
