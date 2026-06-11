<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<style>
    * { box-sizing: border-box; margin: 0; padding: 0; }
    body { font-family: Arial, sans-serif; background: #f2f2f2; font-size: 14px; color: #222; }
    .navbar { background: #3a3a8c; padding: 10px 24px; display: flex; align-items: center; justify-content: space-between; }
    .navbar .logo { color: #fff; font-weight: bold; font-size: 14px; text-decoration: none; }
    .navbar .nav-links { display: flex; align-items: center; gap: 20px; }
    .navbar .nav-links a { color: #ccc; font-size: 13px; text-decoration: none; }
    .navbar .nav-links a:hover { color: #fff; }
    .navbar .nav-links a.logout { color: #ffdd88; }
    .profil-icon { display: flex; align-items: center; justify-content: center; width: 32px; height: 32px; border-radius: 50%; background: #ffffff30; color: #fff; font-weight: bold; font-size: 13px; text-decoration: none; cursor: pointer; border: 2px solid #ffffff50; }
    .profil-icon:hover { background: #ffffff50; }
    .container { padding: 24px; max-width: 800px; margin: 0 auto; }
    h2 { font-size: 17px; margin-bottom: 16px; }
    input, select { border: 1px solid #ccc; border-radius: 4px; padding: 7px 10px; font-size: 13px; font-family: Arial, sans-serif; outline: none; background: #fff; }
    input:focus, select:focus { border-color: #3a3a8c; }
    .btn { background: #3a3a8c; color: #fff; border: none; border-radius: 4px; padding: 8px 16px; font-size: 13px; cursor: pointer; font-family: Arial, sans-serif; }
    .btn-danger { background: transparent; border: 1px solid #ccc; color: #888; border-radius: 4px; padding: 4px 10px; font-size: 12px; cursor: pointer; }
    .btn-danger:hover { border-color: #c00; color: #c00; }
    table { width: 100%; border-collapse: collapse; background: #fff; border-radius: 6px; overflow: hidden; }
    th { background: #f8f8f8; padding: 10px 12px; text-align: left; font-size: 12px; color: #666; border-bottom: 1px solid #e0e0e0; font-weight: 600; }
    td { padding: 10px 12px; border-bottom: 1px solid #f0f0f0; font-size: 13px; }
    tr:last-child td { border-bottom: none; }
    .badge { display: inline-block; padding: 2px 8px; border-radius: 3px; font-size: 11px; background: #e8e8ff; color: #3a3a8c; }
    .alert-success { background: #e8ffe8; border: 1px solid #aaddaa; color: #2a6e2a; border-radius: 4px; padding: 10px 14px; margin-bottom: 16px; font-size: 13px; }
    .alert-error { background: #ffe8e8; border: 1px solid #ddaaaa; color: #8b0000; border-radius: 4px; padding: 10px 14px; margin-bottom: 16px; font-size: 13px; }
</style>

<nav class="navbar">
    <a class="logo" href="#">Gestion Dépenses</a>
    <div class="nav-links">
        <c:if test="${not empty sessionScope.user}">
            <a href="${pageContext.request.contextPath}/depenses">Mes Dépenses</a>
            <a href="${pageContext.request.contextPath}/categories">Mes Catégories</a>
            <a class="logout" href="${pageContext.request.contextPath}/auth/deconnexion">Déconnexion</a>
            <a class="profil-icon" href="${pageContext.request.contextPath}/auth/profil" title="Mon profil">
                    ${sessionScope.user.prenom.substring(0,1)}${sessionScope.user.nom.substring(0,1)}
            </a>
        </c:if>
        <c:if test="${empty sessionScope.user}">
            <a href="${pageContext.request.contextPath}/connexion.jsp">Connexion</a>
            <a href="${pageContext.request.contextPath}/inscription.jsp">Inscription</a>
        </c:if>
    </div>
</nav>
