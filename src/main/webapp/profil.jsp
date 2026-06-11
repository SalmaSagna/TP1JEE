<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Mon Profil</title>
</head>
<body>
<jsp:include page="navbar.jsp" />

<div style="max-width:420px; margin:40px auto;">

    <% if (request.getAttribute("succes") != null) { %>
    <div class="alert-success">${succes}</div>
    <% } %>
    <% if (request.getAttribute("erreur") != null) { %>
    <div class="alert-error">${erreur}</div>
    <% } %>

    <%-- Bloc infos --%>
    <div style="background:#fff; border:1px solid #ddd; border-radius:6px; padding:24px; margin-bottom:16px;">
        <h2 style="font-size:16px; margin-bottom:18px;">Informations personnelles</h2>
        <form action="${pageContext.request.contextPath}/auth/profil" method="post">
            <input type="hidden" name="action" value="modifierInfos">

            <div style="margin-bottom:14px;">
                <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Prénom</label>
                <input type="text" name="prenom" style="width:100%;" value="${sessionScope.user.prenom}" required>
            </div>

            <div style="margin-bottom:14px;">
                <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Nom</label>
                <input type="text" name="nom" style="width:100%;" value="${sessionScope.user.nom}" required>
            </div>

            <div style="margin-bottom:14px;">
                <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Email</label>
                <input type="email" name="email" style="width:100%;" value="${sessionScope.user.email}" required>
            </div>

            <%-- AJOUT : Sélection de la Devise par défaut --%>
            <div style="margin-bottom:16px;">
                <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Devise par défaut</label>
                <select name="devise" style="width:100%; padding: 6px; border: 1px solid #ccc; border-radius: 4px; background: #fff;" required>
                    <option value="Franc" ${sessionScope.user.deviseParDefaut == 'Franc' ? 'selected' : ''}>Franc FCFA (XOF)</option>
                    <option value="Euro" ${sessionScope.user.deviseParDefaut == 'Euro' ? 'selected' : ''}>Euro (€)</option>
                    <option value="Dollar" ${sessionScope.user.deviseParDefaut == 'Dollar' ? 'selected' : ''}>Dollar ($)</option>
                </select>
            </div>

            <button type="submit" class="btn">Enregistrer</button>
        </form>
    </div>

    <%-- Bloc mot de passe --%>
    <div style="background:#fff; border:1px solid #ddd; border-radius:6px; padding:24px;">
        <h2 style="font-size:16px; margin-bottom:18px;">Changer le mot de passe</h2>
        <form action="${pageContext.request.contextPath}/auth/profil" method="post">
            <input type="hidden" name="action" value="modifierMotDePasse">
            <div style="margin-bottom:14px;">
                <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Mot de passe actuel</label>
                <input type="password" name="ancienPassword" style="width:100%;" placeholder="••••••••" required>
            </div>
            <div style="margin-bottom:14px;">
                <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Nouveau mot de passe</label>
                <input type="password" name="nouveauPassword" style="width:100%;" placeholder="••••••••" required>
            </div>
            <div style="margin-bottom:16px;">
                <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Confirmer</label>
                <input type="password" name="confirmPassword" style="width:100%;" placeholder="••••••••" required>
            </div>
            <button type="submit" class="btn">Changer le mot de passe</button>
        </form>
    </div>

</div>
</body>
</html>