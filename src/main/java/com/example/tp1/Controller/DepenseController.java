package com.example.tp1.Controller;

import com.example.tp1.Model.Categorie;
import com.example.tp1.Model.Depense;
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
import java.math.BigDecimal;
import java.time.LocalDate;

@WebServlet("/depenses")
public class DepenseController extends HttpServlet {

    private DepenseService depenseService;
    private CategorieService categorieService;

    @Override
    public void init() throws ServletException {
        IDepenseDAO depenseDAO = new DepenseDAOImplement();
        ICategorieDAO categorieDAO = new CategorieDAOImplement();
        this.depenseService = new DepenseService(depenseDAO);
        this.categorieService = new CategorieService(categorieDAO);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Utilisateur userConnecte = (session != null) ? (Utilisateur) session.getAttribute("user") : null;

        if (userConnecte == null) {
            response.sendRedirect(request.getContextPath() + "/connexion.jsp");
            return;
        }

        request.setAttribute("listeDepenses", depenseService.listerParUtilisateur(userConnecte.getId()));
        request.setAttribute("listeCategories", categorieService.listerParUtilisateur(userConnecte.getId()));
        request.getRequestDispatcher("/depenses.jsp").forward(request, response);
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
            String description   = request.getParameter("description");
            String montantStr    = request.getParameter("montant");
            String categorieIdStr = request.getParameter("categorieId");
            String lieu          = request.getParameter("lieu");
            String moyenPaiement = request.getParameter("moyenPaiement");

            // Validation description
            if (description == null || description.trim().isEmpty()) {
                retourAvecErreur(request, response, userConnecte, "La description est obligatoire.");
                return;
            }

            // Validation montant
            if (montantStr == null || montantStr.trim().isEmpty()) {
                retourAvecErreur(request, response, userConnecte, "Le montant est obligatoire.");
                return;
            }

            BigDecimal montant;
            try {
                montant = new BigDecimal(montantStr);
            } catch (NumberFormatException e) {
                retourAvecErreur(request, response, userConnecte, "Le montant est invalide.");
                return;
            }

            if (montant.compareTo(BigDecimal.ZERO) <= 0) {
                retourAvecErreur(request, response, userConnecte, "Le montant doit être supérieur à 0.");
                return;
            }

            // Validation catégorie
            if (categorieIdStr == null || categorieIdStr.isEmpty()) {
                retourAvecErreur(request, response, userConnecte, "Veuillez choisir une catégorie.");
                return;
            }

            int catId = Integer.parseInt(categorieIdStr);
            Categorie cat = new Categorie();
            cat.setId(catId);

            Depense d = new Depense();
            d.setDescription(description.trim());
            d.setMontant(montant);
            d.setDate(LocalDate.now());
            d.setLieu(lieu);
            d.setMoyenPaiement(moyenPaiement);
            d.setUtilisateur(userConnecte);
            d.setCategorie(cat);

            depenseService.addDepense(d);
            response.sendRedirect(request.getContextPath() + "/depenses");

        } else if ("supprimer".equals(action)) {
            String idStr = request.getParameter("id");
            if (idStr == null || idStr.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/depenses");
                return;
            }
            int depenseId = Integer.parseInt(idStr);
            Depense d = new Depense();
            d.setId(depenseId);
            depenseService.deleteDepense(d);
            response.sendRedirect(request.getContextPath() + "/depenses");
        }
    }

    // Méthode utilitaire : recharge la vue avec un message d'erreur
    private void retourAvecErreur(HttpServletRequest request, HttpServletResponse response,
                                  Utilisateur userConnecte, String message) throws ServletException, IOException {
        request.setAttribute("erreur", message);
        request.setAttribute("listeDepenses", depenseService.listerParUtilisateur(userConnecte.getId()));
        request.setAttribute("listeCategories", categorieService.listerParUtilisateur(userConnecte.getId()));
        request.getRequestDispatcher("/depenses.jsp").forward(request, response);
    }
}