package com.example.tp1.Repository;

import com.example.tp1.Model.Categorie;

import java.util.List;

public interface ICategorieDAO extends GenericDAO<Categorie> {
    List<Categorie> findByUtilisateurId(int utilisateurId);
    public Categorie findByNomAndUtilisateur(String nom, int utilisateurId);
}
