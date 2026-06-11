package com.example.tp1.Model;

import lombok.*;

import jakarta.persistence.*;

@Entity
@Data
public class Utilisateur{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;

    private String prenom;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String motDePasse;

    @Column(nullable = false)
    private String deviseParDefaut = "Franc";
}