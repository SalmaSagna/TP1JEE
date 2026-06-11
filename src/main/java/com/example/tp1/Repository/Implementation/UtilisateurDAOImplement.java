package com.example.tp1.Repository.Implementation;

import com.example.tp1.Model.Utilisateur;
import com.example.tp1.Repository.IUtilisteurDAO;
import com.example.tp1.config.FactoryJPA;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import static com.example.tp1.config.FactoryJPA.getEntityManager;

public class UtilisateurDAOImplement  extends GenericDAOImplement<Utilisateur> implements IUtilisteurDAO {
    public UtilisateurDAOImplement() {super(Utilisateur.class);}

    @Override
    public Utilisateur findByEmail(String email) {
        EntityManager em = FactoryJPA.getEntityManager();
        try {
            return em.createQuery("SELECT u FROM Utilisateur u WHERE u.email = :email", Utilisateur.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }
}
