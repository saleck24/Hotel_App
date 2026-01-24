<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>


<html>
<head>
    <title>Mes Réservations</title>
<style>
body {
font-family: Arial, sans-serif;
}

/* Titre centré */
.title {
    text-align: center;
    margin-top: 40px;
    margin-bottom: 20px;
}

/* Boutons */
.btn {
    padding: 8px 14px;
    border-radius: 5px;
    text-decoration: none;
    color: white;
    font-weight: bold;
    font-size: 14px;
}

/* Déconnexion */
.btn-logout {
    background-color: #7f8c8d;
}

/* Retour */
.btn-back {
    background-color: #3498db;
}

/* Position Déconnexion */
.top-right {
    position: absolute;
    top: 20px;
    right: 20px;
}

/* Conteneur table */
.table-container {
    display: flex;
    justify-content: center;
    margin-top: 20px;
}

/* En-tête au-dessus de la table */
.table-header {
    width: 80%;
    display: flex;
    justify-content: flex-start;
    margin: 0 auto 10px auto;
}

/* Table */
table {
    width: 80%;
    border-collapse: collapse;
}

th, td {
    border: 1px solid black;
    padding: 8px;
    text-align: center;
}

th {
    background-color: #f2f2f2;
}

/* Bloc utilisateur en haut à droite */
.user-box {
    display: flex;
    align-items: center;
    gap: 10px;
}

/* Cercle utilisateur */
.user-circle {
    width: 38px;
    height: 38px;
    background-color: #bdc3c7;
    color: white;
    font-size: 18px;
    font-weight: bold;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
}

/* Nom utilisateur */
.user-name {
    font-weight: bold;
    color: #2c3e50;
}  

/* Styles modal */
.modal {
    display: none; /* caché par défaut */
    position: fixed;
    z-index: 1000; /* au-dessus de tout */
    left: 0;
    top: 0;
    width: 100%;
    height: 100%;
    overflow: auto;
    background-color: rgba(0,0,0,0.5); /* fond semi-transparent */
}

.modal-content {
    background-color: #fefefe;
    margin: 10% auto; /* centrer verticalement et horizontalement */
    padding: 20px;
    border: 1px solid #888;
    width: 400px;
    border-radius: 8px;
    position: relative;
}

/* Bouton de fermeture */
.close {
    color: #aaa;
    float: right;
    font-size: 28px;
    font-weight: bold;
    cursor: pointer;
}

.close:hover,
.close:focus {
    color: black;
    text-decoration: none;
}
.no-reservation {
    text-align: center;
    margin-top: 30px;
    font-size: 16px;
    color: #555;
}
	
</style>
</head>
<div class="top-left user-box">
    <div class="user-circle">
        👤
    </div>
    <span class="user-name">
        ${sessionScope.user.nom}
    </span>
</div>
<div class="top-right">
    <a href="${pageContext.request.contextPath}/logout" class="btn btn-logout">
        Déconnexion
    </a>
</div>

<body>

<h2 class="title">Mes Réservations</h2>

<div class="table-header">
	    <a href="${pageContext.request.contextPath}/client/chambres" class="btn btn-back">
	        ← Retour aux chambres
	    </a>
</div>

 <script>
        function confirmerAnnulation() {
            return confirm("Voulez-vous annuler la réservation ?");
        }
  </script>

<c:if test="${empty reservations}">
    <p class="no-reservation">Vous n'avez aucune réservation pour le moment.</p>
</c:if>

<c:if test="${not empty reservations}">

	
	<div class="table-container">
	
	    <table border="1">
	        <tr>
	            <th>Numéro de chambre</th>
	            <th>Type</th>
	            <th>Date début</th>
	            <th>Date fin</th>
	            <th>Prix total</th>
	            <th>Statut</th>
	            <th>Action</th>
	            <th>Avis</th>
	        </tr>
	
	        <c:forEach var="r" items="${reservations}">
	            <tr>
	                <td>${r.chambreNumero}</td>
					<td>${r.chambreType}</td>
	                <td>
	    				<fmt:formatDate value="${r.dateDebut}" pattern="dd/MM/yyyy" />
					</td>
					<td>
					    <fmt:formatDate value="${r.dateFin}" pattern="dd/MM/yyyy" />
					</td>
	                <td>${r.total} MRU</td>
	                <td>
					    <c:choose>
					        <c:when test="${r.statut eq 'CONFIRMEE'}">
					            <span style="color: green; font-weight: bold;">
					                CONFIRMEE
					            </span>
					        </c:when>
					
					        <c:when test="${r.statut eq 'EN_ATTENTE'}">
					            <span style="color: orange; font-weight: bold;">
					                EN ATTENTE
					            </span>
					        </c:when>
					
					        <c:when test="${r.statut eq 'ANNULEE'}">
					            <span style="color: red; font-weight: bold;">
					                ANNULEE
					            </span>
					        </c:when>
					    </c:choose>
					</td>
	
	
	                <td>
	                    <!-- Bouton Annuler si la réservation est confirmée -->
	                    <c:if test="${r.statut eq 'CONFIRMEE'}">
	                        <form action="${pageContext.request.contextPath}/reservation-cancel"
	                              method="post"
	                              onsubmit="return confirmerAnnulation();">
	                            <input type="hidden" name="reservationId" value="${r.id}">
	                            <button type="submit" 
	                            		style="background:red;color:white;border:none;padding:6px 12px;border-radius:5px;cursor:pointer;">Annuler
	                            </button>
	                        </form>
	                    </c:if>
	
	                    <!-- Bouton WhatsApp si la réservation est en attente -->
	                    <c:if test="${r.statut eq 'EN_ATTENTE'}">
	                       <span>
					            Veuillez envoyer la preuve de paiement sur WhatsApp :
					            <b>+222 43455259</b>
					        </span>
					        <br><br>
					        <a href="https://wa.me/22243455259?text=Bonjour,%20j’ai%20effectué%20le%20paiement%20pour%20ma%20réservation%20N°%20${r.id}."
					           target="_blank"
					           style="background:#25D366;color:white;padding:6px 10px;
					                  text-decoration:none;border-radius:5px;">
					            📱 WhatsApp
					        </a>
	                    </c:if>
	                    <!-- Si ANNULEE → rien -->
					    <c:if test="${r.statut eq 'ANNULEE'}">
					        <span style="color:gray;">Aucune action</span>
					    </c:if>
	                </td>
	                <td>
					    <!-- Laisser un avis UNIQUEMENT si confirmée et pas encore notée -->
					    <c:if test="${r.statut eq 'CONFIRMEE' && !r.hasFeedback}">
					        <button onclick="openFeedbackModal(${r.id})"
					                style="background:#f1c40f;color:black;border:none;
					                       padding:6px 12px;border-radius:5px;cursor:pointer;">
					            ⭐ Laisser un avis
					        </button>
					    </c:if>
					
					    <!-- Avis déjà envoyé -->
					    <c:if test="${r.hasFeedback}">
					        <span style="color:green;font-weight:bold;">Avis envoyé</span>
					    </c:if>
					</td>
	            </tr>
	        </c:forEach>
	    </table>
	   </div>
</c:if>

<br>
<!-- ===== MODAL AVIS CLIENT ===== -->
<div id="feedbackModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeFeedbackModal()">&times;</span>

        <h3>Laisser un avis</h3>

        <form action="${pageContext.request.contextPath}/feedback/add" method="post">
            <input type="hidden" name="reservationId" id="feedbackReservationId">

            <label>Note :</label><br>
            <select name="note" required>
                <option value="5">⭐⭐⭐⭐⭐</option>
                <option value="4">⭐⭐⭐⭐</option>
                <option value="3">⭐⭐⭐</option>
                <option value="2">⭐⭐</option>
                <option value="1">⭐</option>
            </select><br><br>

            <label>Commentaire :</label><br>
            <textarea name="commentaire" rows="4" required></textarea><br><br>

            <button type="submit"
                    style="background:#2ecc71;color:white;border:none;
                           padding:8px 14px;border-radius:5px;">
                Envoyer
            </button>
        </form>
    </div>
</div>
<script>
function openFeedbackModal(reservationId) {
    document.getElementById("feedbackReservationId").value = reservationId;
    document.getElementById("feedbackModal").style.display = "block";
}

function closeFeedbackModal() {
    document.getElementById("feedbackModal").style.display = "none";
}
//fermer la modal si on clique en dehors
window.onclick = function(event) {
    var modal = document.getElementById("feedbackModal");
    if (event.target == modal) {
        modal.style.display = "none";
    }
}
</script>
</body>
</html>
