<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>Modifier la chambre</h2>

<div class="card">
    <form action="${pageContext.request.contextPath}/chambreEdit" method="post">
        <input type="hidden" name="id" value="${chambre.id}" />

        <label for="numero">Numéro</label>
        <input type="text" id="numero" name="numero" value="${chambre.numero}" required /><br><br>

        <label for="type">Type</label>
        <input type="text" id="type" name="type" value="${chambre.type}" required /><br><br>

        <label for="prix">Prix</label>
        <input type="number" id="prix" name="prix" step="0.01" value="${chambre.prix}" required /><br><br>

        <label for="capacite">Capacité</label>
        <input type="number" id="capacite" name="capacite" value="${chambre.capacite}" required /><br><br>

        <label for="status">Status</label>
        <select id="status" name="status">
            <option value="Disponible" ${chambre.status == 'Disponible' ? 'selected' : ''}>Disponible</option>
            <option value="Occupée" ${chambre.status == 'Occupée' ? 'selected' : ''}>Occupée</option>
            <option value="En nettoyage" ${chambre.status == 'En nettoyage' ? 'selected' : ''}>En nettoyage</option>
        </select><br><br>

        <label for="description">Description</label>
        <textarea id="description" name="description">${chambre.description}</textarea><br><br>

        <input type="submit" value="Mettre à jour"/>
    </form>

    <c:if test="${not empty error}">
        <p class="error">${error}</p>
    </c:if>
</div>

