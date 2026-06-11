package com.example.tp1.config;

import jakarta.persistence.*;;

public class FactoryJPA {
    public static EntityManagerFactory emf;
    public FactoryJPA(){};

    public static EntityManagerFactory getEmf(){
        if(emf==null) emf = Persistence.createEntityManagerFactory("tp1");
        return emf;
    }

    public static EntityManager getEntityManager(){
        return getEmf().createEntityManager();
    }
}
