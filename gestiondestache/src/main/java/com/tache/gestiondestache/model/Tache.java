package com.tache.gestiondestache.model;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "taches")
@Data
public class Tache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    private String description;

    @Enumerated(EnumType.STRING)
    private Statut statut;

    public Tache() {}

    // Constructeur
    public Tache(Long id, String titre, String description, Statut statut) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.statut = statut;
    }
}