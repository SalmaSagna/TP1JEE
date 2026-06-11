<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Inscription</title>
</head>
<body>
<jsp:include page="navbar.jsp" />

<div style="max-width:340px; margin:40px auto; background:#fff; border:1px solid #ddd; border-radius:6px; padding:28px;">
    <h2 style="text-align:center; margin-bottom:20px; font-size:17px;">Créer un compte</h2>

    <form action="${pageContext.request.contextPath}/auth/inscription" method="post">
        <div style="margin-bottom:14px;">
            <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Prénom</label>
            <input type="text" name="prenom" style="width:100%;" placeholder="Oumy" required>
        </div>
        <div style="margin-bottom:14px;">
            <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Nom</label>
            <input type="text" name="nom" style="width:100%;" placeholder="Sarr" required>
        </div>
        <div style="margin-bottom:14px;">
            <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Email</label>
            <input type="email" name="email" style="width:100%;" placeholder="vous@exemple.com" required>
        </div>
        <div style="margin-bottom:14px;">
            <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Mot de passe</label>
            <input type="password" name="password" style="width:100%;" placeholder="••••••••" required>
        </div>
        <button type="submit" class="btn" style="width:100%; padding:10px;">S'inscrire</button>
    </form>
</div>
</body>
</html>
