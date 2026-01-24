<h2>Ajouter une chambre</h2>

<div class="card">
    <form action="${pageContext.request.contextPath}/chambreAdd" method="post">
        <label>Numéro</label>
        <input type="text" name="numero" required /><br><br>

        <label>Type</label>
        <input type="text" name="type" required /><br><br>

        <label>Prix</label>
        <input type="number" name="prix" step="0.01" required /><br><br>

        <label>Capacité</label>
        <input type="number" name="capacite" required /><br><br>

        <label>Status</label>
        <select name="status">
            <option value="Disponible">Disponible</option>
            <option value="Occupée">Occupée</option>
            <option value="En nettoyage">En nettoyage</option>
        </select><br><br>

        <label>Description</label>
        <textarea name="description"></textarea><br><br>

        <input type="submit" value="Ajouter">
    </form>
</div>
