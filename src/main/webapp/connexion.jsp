<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Connexion</title>
</head>
<body>
<jsp:include page="navbar.jsp" />

<div style="max-width:340px; margin:40px auto; background:#fff; border:1px solid #ddd; border-radius:6px; padding:28px;">
    <h2 style="text-align:center; margin-bottom:20px; font-size:17px;">Connexion</h2>

    <% if (request.getParameter("success") != null) { %>
    <div class="alert-success">${param.success}</div>
    <% } %>
    <% if (request.getAttribute("erreur") != null) { %>
    <div class="alert-error">${erreur}</div>
    <% } %>

    <form action="${pageContext.request.contextPath}/auth/connexion" method="post">
        <div style="margin-bottom:14px;">
            <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Email</label>
            <input type="email" name="email" style="width:100%;" placeholder="vous@exemple.com" required>
        </div>
        <div style="margin-bottom:6px;">
            <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Mot de passe</label>
            <input type="password" name="password" style="width:100%;" placeholder="••••••••" required>
        </div>
        <div style="text-align:right; margin-bottom:16px;">
            <a href="${pageContext.request.contextPath}/motdepasseoublie.jsp" style="font-size:12px; color:#3a3a8c;">Mot de passe oublié ?</a>
        </div>
        <button type="submit" class="btn" style="width:100%; padding:10px;">Se connecter</button>
    </form>

    <p style="text-align:center; margin-top:14px; font-size:13px; color:#666;">
        Pas de compte ? <a href="inscription.jsp" style="color:#3a3a8c;">Inscrivez-vous</a>
    </p>
    <% if (request.getAttribute("successMessage") != null) { %>
    <div class="alert alert-success"><%= request.getAttribute("successMessage") %></div>
    <% } %>
</div>
</body>
</html>
