package com.example.tp1.Service;

import com.example.tp1.Model.Utilisateur;
import com.example.tp1.Repository.IUtilisteurDAO;

import java.util.List;

public class UtilisateurService {
    private final IUtilisteurDAO utilisateurDAO;

    public UtilisateurService(IUtilisteurDAO utilisateurDAO) {
        this.utilisateurDAO = utilisateurDAO;
    }

    public void addUtilisateur(Utilisateur u) {
        utilisateurDAO.add(u);
    }

    public List<Utilisateur> getAllUtilisateur() {
        return utilisateurDAO.getAll();
    }

    public void updateUtilisateur(Utilisateur u) {
        utilisateurDAO.update(u);
    }

    public void deleteUtilisateur(Utilisateur u) {
        utilisateurDAO.delete(u);
    }

    // Passerelle vers la méthode spécifique du DAO pour l'authentification
    public Utilisateur findByEmail(String email) {
        return utilisateurDAO.findByEmail(email);
    }
}
