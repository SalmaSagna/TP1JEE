package com.example.tp1.Repository;

import com.example.tp1.Model.Utilisateur;

public interface IUtilisteurDAO extends GenericDAO<Utilisateur> {
    Utilisateur findByEmail(String email);
}
