<h2>Réserver une chambre</h2>

<form action="${pageContext.request.contextPath}/reservation" method="post">
    <input type="hidden" name="chambreId" value="${chambreId}"/>

    Date début :
    <input type="date" name="dateDebut" required /><br><br>

    Date fin :
    <input type="date" name="dateFin" required /><br><br>

    <button type="submit" class="btn btn-reserver">
        Confirmer la réservation
    </button>
</form>
