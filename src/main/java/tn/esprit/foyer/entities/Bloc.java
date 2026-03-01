package tn.esprit.foyer.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Bloc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("idBloc")
    private Long idBloc;

    @JsonProperty("nomBloc")
    private String nomBloc;

    @JsonProperty("capaciteBloc")
    private Long capaciteBloc;

    @ManyToOne
    @JsonIgnore
    Foyer foyer;

    @OneToMany(mappedBy = "bloc")
    @JsonIgnore
    private Set<Chambre> chambers;
}
