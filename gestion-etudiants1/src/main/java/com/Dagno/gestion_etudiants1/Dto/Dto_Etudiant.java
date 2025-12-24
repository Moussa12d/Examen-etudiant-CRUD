package com.Dagno.gestion_etudiants1.Dto;


import com.Dagno.gestion_etudiants1.Enumeration.NiveauEtude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Dto_Etudiant {
    private int id;
    private String nom;
    private String prenom;
    private String mail;
    private NiveauEtude niveauEtude;
}