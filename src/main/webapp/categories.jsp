<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Mes Catégories</title>
</head>
<body>
<jsp:include page="navbar.jsp" />

<div class="container">
    <h2>Mes Catégories</h2>

    <form action="${pageContext.request.contextPath}/categories?action=ajouter" method="post" style="display:flex; gap:8px; margin-bottom:24px;">
        <input type="text" name="nom" placeholder="Nouvelle catégorie" style="width:220px;" required>
        <button type="submit" class="btn">Ajouter</button>
    </form>

    <div style="max-width:400px;">
        <c:forEach items="${listeCategories}" var="cat">
            <div style="display:flex; justify-content:space-between; align-items:center; background:#fff; border:1px solid #e0e0e0; border-radius:4px; padding:10px 14px; margin-bottom:8px; font-size:13px;">
                <span>${cat.nom}</span>
                <form action="${pageContext.request.contextPath}/categories?action=supprimer" method="post" style="margin:0;">
                    <input type="hidden" name="id" value="${cat.id}">
                    <button type="submit" class="btn-danger">X</button>
                </form>
            </div>
        </c:forEach>
    </div>
</div>
</body>
</html>
