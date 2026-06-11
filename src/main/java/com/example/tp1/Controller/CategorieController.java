package com.example.tp1.Controller;

import com.example.tp1.Model.Categorie;
import com.example.tp1.Model.Utilisateur;
import com.example.tp1.Repository.ICategorieDAO;
import com.example.tp1.Repository.IDepenseDAO;
import com.example.tp1.Repository.Implementation.CategorieDAOImplement;
import com.example.tp1.Repository.Implementation.DepenseDAOImplement;
import com.example.tp1.Service.CategorieService;
import com.example.tp1.Service.DepenseService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/categories")
public class CategorieController extends HttpServlet {

    private CategorieService categorieService;
    private DepenseService depenseService;

    @Override
    public void init() throws ServletException {
        ICategorieDAO categorieDAO = new CategorieDAOImplement();
        IDepenseDAO depenseDAO = new DepenseDAOImplement();

        this.categorieService = new CategorieService(categorieDAO);
        this.depenseService = new DepenseService(depenseDAO);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utilisateur userConnecte = (session != null) ? (Utilisateur) session.getAttribute("user") : null;

        if (userConnecte == null) {
            response.sendRedirect(request.getContextPath() + "/connexion.jsp");
            return;
        }

        // Récupérer uniquement les catégories de cet utilisateur
        request.setAttribute("listeCategories", categorieService.listerParUtilisateur(userConnecte.getId()));
        request.getRequestDispatcher("/categories.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utilisateur userConnecte = (session != null) ? (Utilisateur) session.getAttribute("user") : null;

        if (userConnecte == null) {
            response.sendRedirect(request.getContextPath() + "/connexion.jsp");
            return;
        }

        String action = request.getParameter("action");

        if ("ajouter".equals(action)) {
            String nomCat = request.getParameter("nom");

            try {
                if (nomCat == null || nomCat.trim().isEmpty()) {
                    throw new RuntimeException("Le nom de la catégorie est obligatoire.");
                }

                if (categorieService.chercherParNomEtUtilisateur(nomCat.trim(), userConnecte.getId()) != null) {
                    throw new RuntimeException("Vous possédez déjà une catégorie portant ce nom.");
                }

                Categorie c = new Categorie();
                c.setNom(nomCat.trim());
                c.setUtilisateur(userConnecte);

                categorieService.addCategorie(c);
                response.sendRedirect(request.getContextPath() + "/categories");
            } catch (Exception e) {
                request.setAttribute("erreur", e.getMessage());
                doGet(request, response);
            }
        } else if ("supprimer".equals(action)) {
            try {
                int catId = Integer.parseInt(request.getParameter("id"));

                //Blocage si des depenses y sont rattachées
                long count = depenseService.compterParCategorie(catId);
                if (count > 0) {
                    throw new RuntimeException("Impossible de supprimer : cette catégorie est reliée à " + count + " dépenses.");
                }

                Categorie c = new Categorie();
                c.setId(catId);

                categorieService.deleteCategorie(c);
                response.sendRedirect(request.getContextPath() + "/categories");
            } catch (Exception e) {
                request.setAttribute("erreur", e.getMessage());
                doGet(request, response);
            }
        }
    }
}