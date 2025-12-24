package com.Dagno.gestion_etudiants1.Entite;

import com.Dagno.gestion_etudiants1.Entite.Entite_Inscription;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "Filiere")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Entite_Filiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;
    private String code;

    @OneToMany(mappedBy = "filiere", cascade = CascadeType.ALL)
    private List<Entite_Inscription> inscriptions;
}
