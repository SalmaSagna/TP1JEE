package com.example.tp1.Service;

import com.example.tp1.Model.Categorie;
import com.example.tp1.Repository.ICategorieDAO;

import java.util.List;

public class CategorieService {
    private final ICategorieDAO categorieDAO;

    public CategorieService(ICategorieDAO categorieDAO) {
        this.categorieDAO = categorieDAO;
    }

    public void addCategorie(Categorie c) {
        categorieDAO.add(c);
    }

    public List<Categorie> getAllCategorie() {
        return categorieDAO.getAll();
    }

    public void updateCategorie(Categorie c) {
        categorieDAO.update(c);
    }

    public void deleteCategorie(Categorie c) {
        categorieDAO.delete(c);
    }

    public List<Categorie> listerParUtilisateur(int utilisateurId) {
        return categorieDAO.findByUtilisateurId(utilisateurId);
    }

    public Categorie chercherParNomEtUtilisateur(String nom, int utilisateurId) {
        return categorieDAO.findByNomAndUtilisateur(nom, utilisateurId);
    }
}
