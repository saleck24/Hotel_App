<h2>Ajouter une chambre</h2>

<div class="card">
    <form action="${pageContext.request.contextPath}/chambreAdd" method="post">
        <label>Numéro</label>
        <input type="text" name="numero" required />

        <label>Type</label>
        <input type="text" name="type" required />

        <label>Prix</label>
        <input type="number" name="prix" step="0.01" required />

        <label>Capacité</label>
        <input type="number" name="capacite" required />

        <label>Status</label>
        <select name="status">
            <option value="Disponible">Disponible</option>
            <option value="Occupée">Occupée</option>
            <option value="En nettoyage">En nettoyage</option>
        </select>

        <label>Description</label>
        <textarea name="description"></textarea>

        <input type="submit" value="Ajouter">
    </form>
</div>
