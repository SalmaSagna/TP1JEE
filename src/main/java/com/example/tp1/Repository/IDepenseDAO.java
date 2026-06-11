package com.example.tp1.Repository;

import com.example.tp1.Model.Depense;

import java.util.List;

public interface IDepenseDAO extends GenericDAO<Depense>{
    List<Depense> findByUtilisateurId(int utilisateurId);
    public long countByCategorieId(int categorieId);
}
