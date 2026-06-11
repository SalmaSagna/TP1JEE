<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Mes Dépenses</title>
</head>
<body>
<jsp:include page="navbar.jsp" />

<div class="container">
    <h2>Mes Dépenses</h2>

    <% if (request.getAttribute("erreur") != null) { %>
    <div class="alert-error">${erreur}</div>
    <% } %>

    <form action="${pageContext.request.contextPath}/depenses?action=ajouter" method="post" style="display:flex; gap:8px; flex-wrap:wrap; align-items:flex-end; margin-bottom:20px;">
        <input type="text" name="description" placeholder="Description (ex: Pizza)" style="flex:2; min-width:140px;" required>
        <input type="number" name="montant" placeholder="Montant" style="width:110px;" required>
        <select name="categorieId" style="width:150px;" required>
            <option value="">-- Catégorie --</option>
            <c:forEach items="${listeCategories}" var="cat">
                <option value="${cat.id}">${cat.nom}</option>
            </c:forEach>
        </select>
        <button type="submit" class="btn">Ajouter</button>
    </form>

    <table>
        <thead>
            <tr>
                <th>Date</th>
                <th>Description</th>
                <th>Montant</th>
                <th>Catégorie</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${listeDepenses}" var="dep">
                <tr>
                    <td>${dep.date}</td>
                    <td>${dep.description}</td>
                    <td><strong>${dep.montant} ${sessionScope.user.deviseParDefaut}</strong></td>
                    <td><span class="badge">${dep.categorie.nom}</span></td>
                    <td>
                        <form action="${pageContext.request.contextPath}/depenses?action=supprimer" method="post" style="display:inline;">
                            <input type="hidden" name="id" value="${dep.id}">
                            <button type="submit" class="btn-danger" onclick="return confirm('Supprimer ?')">Supprimer</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
