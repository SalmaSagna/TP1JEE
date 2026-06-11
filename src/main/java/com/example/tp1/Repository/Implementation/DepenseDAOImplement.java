package com.example.tp1.Repository.Implementation;

import com.example.tp1.Model.Depense;
import com.example.tp1.Repository.IDepenseDAO;
import com.example.tp1.config.FactoryJPA;
import jakarta.persistence.EntityManager;

import java.util.List;

public class DepenseDAOImplement  extends GenericDAOImplement<Depense> implements IDepenseDAO {

    public DepenseDAOImplement() {super(Depense.class);}

    @Override
    public List<Depense> findByUtilisateurId(int utilisateurId) {
        EntityManager em = FactoryJPA.getEntityManager();
        try {
            return em.createQuery("SELECT d FROM Depense d WHERE d.utilisateur.id = :userId", Depense.class)
                     .setParameter("userId", utilisateurId)
                    .getResultList();

        } finally {
            em.close();
        }
    }

    @Override
    public long countByCategorieId(int categorieId) {
        EntityManager em = FactoryJPA.getEntityManager();
        try {
            return em.createQuery("SELECT COUNT(d) FROM Depense d WHERE d.categorie.id = :catId", Long.class)
                    .setParameter("catId", categorieId)
                    .getSingleResult();
        } finally {
            em.close();
        }
    }
}
