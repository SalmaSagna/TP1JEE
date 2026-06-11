<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Réinitialiser le mot de passe</title>
</head>
<body>
<jsp:include page="navbar.jsp" />

<div style="max-width:340px; margin:40px auto; background:#fff; border:1px solid #ddd; border-radius:6px; padding:28px;">
    <h2 style="text-align:center; margin-bottom:8px; font-size:17px;">Nouveau mot de passe</h2>
    <p style="text-align:center; font-size:13px; color:#666; margin-bottom:20px;">Choisissez un nouveau mot de passe.</p>

    <% if (request.getAttribute("erreur") != null) { %>
        <div class="alert-error">${erreur}</div>
    <% } %>

    <form action="${pageContext.request.contextPath}/auth/reinitialiser" method="post">
        <input type="hidden" name="token" value="${param.token}">
        <div style="margin-bottom:14px;">
            <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Nouveau mot de passe</label>
            <input type="password" name="password" style="width:100%;" placeholder="••••••••" required>
        </div>
        <div style="margin-bottom:16px;">
            <label style="display:block; font-size:12px; color:#555; margin-bottom:5px;">Confirmer</label>
            <input type="password" name="passwordConfirm" style="width:100%;" placeholder="••••••••" required>
        </div>
        <button type="submit" class="btn" style="width:100%; padding:10px;">Réinitialiser</button>
    </form>
</div>
</body>
</html>
