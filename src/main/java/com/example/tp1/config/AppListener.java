// src/main/java/com/example/tp1/config/AppListener.java
package com.example.tp1.config;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        FactoryJPA.getEmf(); // déclenche la connexion et la création des tables
        System.out.println("EntityManagerFactory initialisée !");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (FactoryJPA.emf != null) FactoryJPA.emf.close();
    }
}