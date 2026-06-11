package com.example.tp1.Repository.Implementation;

import com.example.tp1.Model.Categorie;
import com.example.tp1.Repository.ICategorieDAO;
import com.example.tp1.config.FactoryJPA;
import jakarta.persistence.EntityManager;

import java.util.List;

import static com.example.tp1.config.FactoryJPA.getEntityManager;

public class CategorieDAOImplement  extends GenericDAOImplement<Categorie> implements ICategorieDAO {
    public CategorieDAOImplement() {
        super(Categorie.class);
    }

    @Override
    public List<Categorie> findByUtilisateurId(int utilisateurId) {
        EntityManager em = FactoryJPA.getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Categorie c WHERE c.utilisateur.id = :userId", Categorie.class)
                    .setParameter("userId", utilisateurId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public Categorie findByNomAndUtilisateur(String nom, int utilisateurId) {
        EntityManager em = FactoryJPA.getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Categorie c WHERE LOWER(c.nom) = LOWER(:nom) AND c.utilisateur.id = :userId", Categorie.class)
                    .setParameter("nom", nom)
                    .setParameter("userId", utilisateurId)
                    .getSingleResult();
        } finally {
            em.close();
        }
    }
}
