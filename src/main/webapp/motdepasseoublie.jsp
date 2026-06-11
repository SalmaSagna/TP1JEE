<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Mot de passe oublié</title>
</head>
<body>
<jsp:include page="navbar.jsp" />

<div style="max-width:340px; margin:40px auto; background:#fff; border:1px solid #ddd; border-radius:6px; padding:28px;">
    <h2 style="text-align:center; margin-bottom:8px; font-size:17px;">Mot de passe oublié</h2>
    <p style="text-align:center; font-size:13px; color:#666; margin-bottom:20px;">
        Entrez votre email et nous vous enverrons un lien de réinitialisation.
    </p>

    <% if (request.getAttribute("succes") != null) { %>
        <div class="alert-success">${succes}</div>
    <% } %>
    <% if (request.getAttribute("erreur") != null) { %>
        <div class="alert-error">${erreur}</div>
    <% } %>

    <form action="${pageContext.request.contextPath}/auth/motdepasseoublie" method="post">
        <div style="margin-bottom:16px;">
            <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Adresse email</label>
            <input type="email" name="email" style="width:100%;" placeholder="vous@exemple.com" required>
        </div>
        <button type="submit" class="btn" style="width:100%; padding:10px;">Envoyer le lien</button>
    </form>

    <p style="text-align:center; margin-top:14px; font-size:13px; color:#666;">
        <a href="connexion.jsp" style="color:#3a3a8c;">Retour à la connexion</a>
    </p>
</div>
</body>
</html>
