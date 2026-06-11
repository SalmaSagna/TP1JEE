package com.example.tp1.Controller;

import com.example.tp1.Model.Categorie;
import com.example.tp1.Model.Utilisateur;
import com.example.tp1.Repository.ICategorieDAO;
import com.example.tp1.Repository.IUtilisteurDAO;
import com.example.tp1.Repository.Implementation.CategorieDAOImplement;
import com.example.tp1.Repository.Implementation.UtilisateurDAOImplement;
import com.example.tp1.Service.CategorieService;
import com.example.tp1.Service.UtilisateurService;
import org.mindrot.jbcrypt.BCrypt;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@WebServlet("/auth/*")
public class UtilisateurController extends HttpServlet {

    private UtilisateurService utilisateurService;
    private CategorieService categorieService;

    // Stockage temporaire des tokens de réinitialisation : token -> email
    // En production, utiliser une table en base de données avec expiration
    private static final Map<String, String> resetTokens = new ConcurrentHashMap<>();

    // Configuration SMTP — à déplacer dans un fichier de config ou variable d'environnement
    private static final String SMTP_HOST     = "smtp.gmail.com";
    private static final String SMTP_PORT     = "587";
    private static final String EMAIL_FROM    = "oumysali.sagna@gmail.com";
    private static final String EMAIL_PASSWORD = "fosqfqjgaqskstlb";

    @Override
    public void init() throws ServletException {
        IUtilisteurDAO utilisateurDAO = new UtilisateurDAOImplement();
        ICategorieDAO categorieDAO = new CategorieDAOImplement();
        this.utilisateurService = new UtilisateurService(utilisateurDAO);
        this.categorieService = new CategorieService(categorieDAO);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();

        if ("/deconnexion".equals(pathInfo)) {
            request.getSession().invalidate();
            response.sendRedirect(request.getContextPath() + "/connexion.jsp");

        } else if ("/profil".equals(pathInfo)) {
            if (request.getSession().getAttribute("user") == null) {
                response.sendRedirect(request.getContextPath() + "/connexion.jsp");
                return;
            }
            request.getRequestDispatcher("/profil.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();

        if ("/inscription".equals(pathInfo)) {
            traiterInscription(request, response);
        } else if ("/connexion".equals(pathInfo)) {
            traiterConnexion(request, response);
        } else if ("/motdepasseoublie".equals(pathInfo)) {
            traiterMotDePasseOublie(request, response);
        } else if ("/reinitialiser".equals(pathInfo)) {
            traiterReinitialisation(request, response);
        } else if ("/profil".equals(pathInfo)) {
            traiterProfil(request, response);
        }
    }

    private void traiterInscription(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nom      = request.getParameter("nom");
        String prenom   = request.getParameter("prenom");
        String email    = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null || email.isEmpty() || password.isEmpty()) {
            request.setAttribute("erreur", "L'email et le mot de passe sont obligatoires.");
            request.getRequestDispatcher("/inscription.jsp").forward(request, response);
            return;
        }

        if (utilisateurService.findByEmail(email) != null) {
            request.setAttribute("erreur", "Cet email est déjà utilisé.");
            request.getRequestDispatcher("/inscription.jsp").forward(request, response);
            return;
        }

        String hashPassword = BCrypt.hashpw(password, BCrypt.gensalt());

        Utilisateur u = new Utilisateur();
        u.setNom(nom);
        u.setPrenom(prenom);
        u.setEmail(email.trim());
        u.setMotDePasse(hashPassword);
        u.setDeviseParDefaut("Franc");

        utilisateurService.addUtilisateur(u);

        Utilisateur utilisateurCree = utilisateurService.findByEmail(email.trim());
        List<String> categoriesParDefaut = Arrays.asList("Ecole", "Transport", "Nourriture", "Loyer", "Divertissement", "Santé", "Shopping", "Epargne", "Autres");
        for (String nomCat : categoriesParDefaut) {
            Categorie c = new Categorie();
            c.setNom(nomCat);
            c.setUtilisateur(utilisateurCree);
            categorieService.addCategorie(c);
        }

        response.sendRedirect(request.getContextPath() + "/connexion.jsp?success=Inscription réussie, connectez-vous.");
    }

    private void traiterConnexion(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email    = request.getParameter("email");
        String password = request.getParameter("password");

        Utilisateur u = utilisateurService.findByEmail(email);

        if (u == null || !BCrypt.checkpw(password, u.getMotDePasse())) {
            request.setAttribute("erreur", "Email ou mot de passe incorrect.");
            request.getRequestDispatcher("/connexion.jsp").forward(request, response);
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute("user", u);
        response.sendRedirect(request.getContextPath() + "/depenses");
    }

    // Mot de passe oublié — envoi email
    private void traiterMotDePasseOublie(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");

        Utilisateur u = utilisateurService.findByEmail(email);
        if (u == null) {
            // On ne révèle pas si l'email existe ou non (sécurité)
            request.setAttribute("succes", "Si cet email existe, un lien de réinitialisation vous a été envoyé.");
            request.getRequestDispatcher("/motdepasseoublie.jsp").forward(request, response);
            return;
        }

        // Génération d'un token unique
        String token = UUID.randomUUID().toString();
        resetTokens.put(token, email);

        // Lien de réinitialisation
        String lien = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
                + request.getContextPath() + "/reinitialiser.jsp?token=" + token;

        try {
            envoyerEmail(email, "Réinitialisation de votre mot de passe",
                    "Bonjour " + u.getPrenom() + ",\n\n"
                            + "Cliquez sur le lien suivant pour réinitialiser votre mot de passe :\n"
                            + lien + "\n\n"
                            + "Ce lien est valable une seule fois.\n\n"
                            + "Si vous n'avez pas fait cette demande, ignorez cet email.");

            request.setAttribute("succes", "Un lien de réinitialisation a été envoyé à " + email);
        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur lors de l'envoi de l'email. Réessayez plus tard.");
        }

        request.getRequestDispatcher("/motdepasseoublie.jsp").forward(request, response);
    }

    // Réinitialisation — nouveau mot de passe
    private void traiterReinitialisation(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String token           = request.getParameter("token");
        String password        = request.getParameter("password");
        String passwordConfirm = request.getParameter("passwordConfirm");

        String email = resetTokens.get(token);

        if (email == null) {
            request.setAttribute("erreur", "Ce lien est invalide ou a déjà été utilisé.");
            request.getRequestDispatcher("/reinitialiser.jsp").forward(request, response);
            return;
        }

        if (!password.equals(passwordConfirm)) {
            request.setAttribute("erreur", "Les mots de passe ne correspondent pas.");
            request.getRequestDispatcher("/reinitialiser.jsp").forward(request, response);
            return;
        }

        Utilisateur u = utilisateurService.findByEmail(email);
        u.setMotDePasse(BCrypt.hashpw(password, BCrypt.gensalt()));
        utilisateurService.updateUtilisateur(u);

        // Invalider le token après usage
        resetTokens.remove(token);

        request.setAttribute("successMessage", "Votre mot de passe a ete reinitialise avec succes. Vous pouvez vous connecter.");
        request.getRequestDispatcher("/connexion.jsp").forward(request, response);
    }

    // Modifier infos ou mot de passe
    private void traiterProfil(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Utilisateur user = (Utilisateur) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/connexion.jsp");
            return;
        }

        String action = request.getParameter("action");

        if ("modifierInfos".equals(action)) {
            String prenom = request.getParameter("prenom");
            String nom    = request.getParameter("nom");
            String email  = request.getParameter("email");
            String devise = request.getParameter("devise");

            user.setPrenom(prenom);
            user.setNom(nom);
            user.setEmail(email);
            user.setDeviseParDefaut(devise);
            utilisateurService.updateUtilisateur(user);

            // Mettre à jour la session
            session.setAttribute("user", user);
            request.setAttribute("succes", "Informations mises à jour.");

        } else if ("modifierMotDePasse".equals(action)) {
            String ancienPassword  = request.getParameter("ancienPassword");
            String nouveauPassword = request.getParameter("nouveauPassword");
            String confirmPassword = request.getParameter("confirmPassword");

            if (!BCrypt.checkpw(ancienPassword, user.getMotDePasse())) {
                request.setAttribute("erreur", "Mot de passe actuel incorrect.");
                request.getRequestDispatcher("/profil.jsp").forward(request, response);
                return;
            }

            if (!nouveauPassword.equals(confirmPassword)) {
                request.setAttribute("erreur", "Les nouveaux mots de passe ne correspondent pas.");
                request.getRequestDispatcher("/profil.jsp").forward(request, response);
                return;
            }

            user.setMotDePasse(BCrypt.hashpw(nouveauPassword, BCrypt.gensalt()));
            utilisateurService.updateUtilisateur(user);
            session.setAttribute("user", user);
            request.setAttribute("succes", "Mot de passe changé avec succès.");
        }

        request.getRequestDispatcher("/profil.jsp").forward(request, response);
    }

    // Envoi email via JavaMail (Gmail SMTP)
    private void envoyerEmail(String destinataire, String sujet, String corps) throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORT);

        Session mailSession = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(EMAIL_FROM, EMAIL_PASSWORD);
            }
        });

        Message message = new MimeMessage(mailSession);
        message.setFrom(new InternetAddress(EMAIL_FROM));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinataire));
        message.setSubject(sujet);
        message.setText(corps);

        Transport.send(message);
    }
}
