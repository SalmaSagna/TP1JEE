package com.example.tp1.Repository.Implementation;

import com.example.tp1.Repository.GenericDAO;
import com.example.tp1.config.FactoryJPA;

import jakarta.persistence.EntityManager;
import java.util.List;

public class GenericDAOImplement<T> implements GenericDAO<T> {
    private Class<T> type;

    public GenericDAOImplement(Class<T> type) {
        this.type = type;
    }

    @Override
    public void add(T entite) {
        EntityManager em = FactoryJPA.getEntityManager();
        em.getTransaction().begin();
        em.persist(entite);
        em.getTransaction().commit();
        em.close();
    }
    @Override
    public T findById(int id) {
        EntityManager em = FactoryJPA.getEntityManager();
        try {
            return em.find(type, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<T> getAll() {
        EntityManager em = FactoryJPA.getEntityManager();
        return em.createQuery("FROM "+type.getSimpleName(),type).getResultList();
        // getSimpleName renvoit le nom de la classe sans tout le chemin du package
    }

    @Override
    public void update(T entite) {
        EntityManager em = FactoryJPA.getEntityManager();
        em.getTransaction().begin();
        em.merge(entite);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void delete(T entite) {
        EntityManager em = FactoryJPA.getEntityManager();
        em.getTransaction().begin();
        T e = em.merge(entite);
        em.remove(e);
        em.getTransaction().commit();
        em.close();
    }
}
