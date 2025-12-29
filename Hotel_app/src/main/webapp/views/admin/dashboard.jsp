<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard Admin</title>
<style>
body {
    font-family: Arial, sans-serif;
    background: #f4f6f8;
    margin: 0;
    padding: 0;
}

/* Titres */
.title {
    text-align: center;
    margin-top: 20px;
    color: #2c3e50;
}

/* Utilisateur */
.top-left {
    position: absolute;
    top: 15px;
    left: 20px;
}

.user-box {
    display: flex;
    align-items: center;
    gap: 10px;
}

.user-circle {
    width: 38px;
    height: 38px;
    background-color: #3498db;
    color: white;
    font-size: 18px;
    font-weight: bold;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
}

.user-name {
    font-weight: bold;
}

/* Boutons */
.btn {
    padding: 7px 12px;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    text-decoration: none;
    font-size: 14px;
    display: inline-block;
    font-weight: bold;
}

.btn-add { background: #f1c40f; color: white;}
.btn-edit { background: #28a745; color: white; }
.btn-delete { background: #dc3545; color: white; }
.btn-logout { background: #7f8c8d; color: white; }

.btn:hover {
    opacity: 0.85;
}

/* Tables */
.table-container {
    display: flex;
    justify-content: center;
    margin-top: 20px;
}

.table-content {
    width: 90%;
}

table {
    width: 100%;
    border-collapse: collapse;
    background: white;
    box-shadow: 0 4px 8px rgba(0,0,0,0.1);
}

th, td {
    padding: 10px;
    text-align: center;
    border-bottom: 1px solid #ddd;
    border-right: 1px solid #ddd;
    border-bottom: 1px solid #ddd;
}

th {
    background: #3498db;
}

tr:hover {
    background: #f9f9f9;
}

/* Statistiques */
.stats-container {
    display: flex;
    justify-content: center;
    gap: 20px;
    margin-top: 30px;
    flex-wrap: wrap;
}

.stat-card {
    background: white;
    width: 260px;
    padding: 20px;
    border-radius: 12px;
    box-shadow: 0 4px 10px rgba(0,0,0,0.15);
    text-align: center;
}

.progress-bar {
    background: #eee;
    border-radius: 20px;
    overflow: hidden;
    height: 25px;
}

.progress-fill {
    height: 100%;
    background: #2ecc71;
    color: white;
    line-height: 25px;
    font-weight: bold;
    transition: width 0.4s ease;
}

/* Modal */
#modalOverlay {
    display: none;
    position: fixed;
    inset: 0;
    background: rgba(0,0,0,0.6);
    z-index: 1000;
}

#modalContent {
    background: white;
    width: 450px;
    margin: 80px auto;
    padding: 20px;
    border-radius: 10px;
    position: relative;
}

/* ================= CHAT ADMIN ================= */

#chatContainer {
    position: fixed;
    bottom: 20px;
    right: 20px;
    width: 320px;
    height: 400px;
    background: white;
    border-radius: 12px;
    box-shadow: 0 6px 15px rgba(0,0,0,0.25);
    display: flex;
    flex-direction: column;
    overflow: hidden;
    transition: all 0.3s ease;
    z-index: 1000;
}

/* Header */
.chat-header {
    background: #3498db;
    color: white;
    padding: 10px;
    font-weight: bold;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.chat-toggle {
    cursor: pointer;
    font-size: 18px;
}

/* Select client */
.chat-select {
    padding: 6px;
    border: none;
    border-bottom: 1px solid #ddd;
    outline: none;
}

/* Messages */
#chatMessages {
    flex: 1;
    padding: 8px;
    overflow-y: auto;
    background: #f9f9f9;
}

/* Input */
.chat-input {
    display: flex;
    border-top: 1px solid #ddd;
}

.chat-input input {
    flex: 1;
    padding: 6px 8px;
    font-size: 13px;
    height: 34px;
    border: none;
    outline: none;
}

.chat-input button {
    background: #2ecc71;
    color: white;
    border: none;
    padding: 0 14px;
    font-weight: bold;
    cursor: pointer;
}

.chat-input button:hover {
    background: #27ae60;
}

/* Mode réduit */
#chatContainer.minimized {
    width: 60px;
    height: 60px;
    border-radius: 50%;
    cursor: pointer;
}

/* Masquer contenu quand réduit */
#chatContainer.minimized .chat-header,
#chatContainer.minimized .chat-select,
#chatContainer.minimized #chatMessages,
#chatContainer.minimized .chat-input {
    display: none;
}

/* Icône */
.chat-icon {
    position: absolute;
    inset: 0;
    font-size: 26px;
    color: white;
    display: none;
    justify-content: center;
    align-items: center;
}

#chatContainer.minimized .chat-icon {
    display: flex;
}

.top-right {
    position: fixed;
    top: 15px;
    right: 20px;
    z-index: 1100;
}


</style>

</head>
<body>
<div class="top-left user-box">
    <div class="user-circle">
        👤
    </div>
    <span class="user-name">
        ${sessionScope.user.nom}
    </span>
</div>
<h1 class="title">Dashboard Admin</h1>

<div class="top-right">
    <a href="/Hotel_app/logout" class="btn btn-logout">Déconnexion</a>
</div>

<h2 style="text-align:center; margin-top:40px;">Statistiques</h2>

<div class="stats-container">

    <!-- Taux d'occupation -->
    <div class="stat-card">
        <h3>Taux d’occupation</h3>
        <div class="progress-bar">
            <div class="progress-fill"
                 style="width:${tauxOccupation}%;">
                ${tauxOccupation}%
            </div>
        </div>
    </div>

    <!-- Revenus -->
    <div class="stat-card">
        <h3>Revenus totaux</h3>
        <p class="stat-value">
            💰 ${revenuTotal} MRU
        </p>
    </div>

    <!-- Feedback -->
    <div class="stat-card">
        <h3>Avis clients</h3>
        <p>⭐ Moyenne : ${noteMoyenne}/5</p>
        <p>🗨 ${totalAvis} avis</p>
    </div>

</div>


<h2 style="text-align:center; margin-top:30px;">Réservations à valider</h2>

<div class="table-container">
    <div class="table-content">
        <table>
            <tr>
                <th>ID Réservation</th>
                <th>Numéro chambre</th>
                <th>Type chambre</th>
                <th>Date début</th>
                <th>Date fin</th>
                <th>Prix total</th>
                <th>Statut</th>
                <th>Action</th>
            </tr>
            <c:forEach var="r" items="${reservations}">
                <tr>
                    <td>${r.id}</td>
                    <td>${r.chambreNumero}</td>
                    <td>${r.chambreType}</td>
                    <td>${r.dateDebut}</td>
                    <td>${r.dateFin}</td>
                    <td>${r.total} MRU</td>
                    <td>${r.statut}</td>
                    <td>
                        <c:if test="${r.statut eq 'EN_ATTENTE'}">
                            <form action="${pageContext.request.contextPath}/reservation-validate"
                                  method="post"
                                  onsubmit="return confirm('Valider cette réservation ?');">
                                <input type="hidden" name="reservationId" value="${r.id}">
                                <button type="submit" class="btn btn-edit">Valider</button>
                            </form>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>
</div>

<h2 style="text-align:center; font-weight:bold; margin-top:30px;">Mes chambres</h2>
		
		
<div class="table-container">
	<div class="table-content">
		<!-- Bouton Ajouter -->
        <div style="margin-bottom:10px;">
            <button class="btn btn-add"
                onclick="openModal('${pageContext.request.contextPath}/chambreAdd')">
                Ajouter une chambre
            </button>
        </div>
		<table>
		    <tr>
		        <th>ID</th>
		        <th>Numéro</th>
		        <th>Type</th>
		        <th>Prix</th>
		        <th>Capacité</th>
		        <th>Status</th>
		        <th>Description</th>
		        <th>Actions</th>
		    </tr>
		    <c:forEach var="c" items="${chambres}">
		        <tr>
		            <td>${c.id}</td>
		            <td>${c.numero}</td>
		            <td>${c.type}</td>
		            <td>${c.prix}</td>
		            <td>${c.capacite}</td>
		            <td>${c.status}</td>
		            <td>${c.description}</td>
		            <td>
		                <!-- Bouton Modifier -->
					    <button class="btn btn-edit"
        					onclick="openModal('${pageContext.request.contextPath}/chambreEdit?id=${c.id}')">
    							Modifier
						</button>

					
					    <!-- Bouton Supprimer -->
					    <a href="${pageContext.request.contextPath}/chambreDelete?id=${c.id}"
					       class="btn btn-delete"
					       onclick="return confirm('Confirmer la suppression ?');">
					        Supprimer
					    </a>
		            </td>
		        </tr>
		    </c:forEach>
		</table>
		<br>
		
      </div>
</div>
<!-- Modal -->
<div id="modalOverlay" style="display:none; position:fixed; top:0; left:0; width:100%; height:100%;
     background:rgba(0,0,0,0.6); z-index:1000;">

    <div id="modalContent" style="
        background:#fff;
        width:450px;
        margin:60px auto;
        padding:20px;
        border-radius:10px;
        position:relative;
    ">
        <button onclick="closeModal()" style="
            position:absolute;
            top:10px;
            right:10px;
            border:none;
            background:red;
            color:white;
            padding:5px 10px;
            cursor:pointer;
        ">X</button>

        <!-- Le contenu JSP sera injecté ici -->
        <div id="modalBody"></div>
    </div>
</div>

<!-- Chat Admin -->
<!-- Chat Admin -->
<div id="chatContainer" class="minimized">

    <div class="chat-header">
        <span>Chat Admin</span>
        <span class="chat-toggle" onclick="toggleChat(event)">—</span>
    </div>

    <select id="chatClientSelect" class="chat-select">
        <option value="">-- Sélectionner un client --</option>
    </select>

    <div id="chatMessages"></div>

    <div class="chat-input">
        <input id="chatInput" type="text" placeholder="Écrire un message..." />
        <button id="chatSend">Envoyer</button>
    </div>

    <!-- Icône quand réduit -->
    <div class="chat-icon">💬</div>

</div>




<script>
function openModal(url) {
    fetch(url)
        .then(response => response.text())
        .then(html => {
            document.getElementById("modalBody").innerHTML = html;
            document.getElementById("modalOverlay").style.display = "block";
        })
        .catch(err => console.error(err));
}

function closeModal() {
    document.getElementById("modalOverlay").style.display = "none";
    document.getElementById("modalBody").innerHTML = "";
}

//ajouter un message
function appendMessage(author, message) {
    const box = document.getElementById("chatMessages");

    const div = document.createElement("div");
    const strong = document.createElement("b");

    strong.textContent = author + " : ";
    div.appendChild(strong);
    div.appendChild(document.createTextNode(message));

    box.appendChild(div);
    box.scrollTop = box.scrollHeight;
}

//reduire la fenêtre du chat
const chatContainer = document.getElementById("chatContainer");

function toggleChat(e) {
    e.stopPropagation();
    chatContainer.classList.toggle("minimized");
}

chatContainer.addEventListener("click", function () {
    if (chatContainer.classList.contains("minimized")) {
        chatContainer.classList.remove("minimized");
    }
});


//=== Chat Admin ===
let wsAdmin;
let currentClientId = null;

function connectChatAdmin() {
    wsAdmin = new WebSocket("ws://" + window.location.host + "${pageContext.request.contextPath}/chat");

    wsAdmin.onopen = () => console.log("WebSocket admin connecté");

    wsAdmin.onmessage = function(e) {
        console.log("Message reçu côté admin:", e.data);
        const data = e.data;

        // Liste des clients
        if (data.startsWith("CLIENTS|")) {
            const select = document.getElementById("chatClientSelect");
            select.innerHTML = "<option value=''>-- Sélectionner un client --</option>";
            data.substring(8).split(";").forEach(c => {
                if (!c) return;
                const [id, name] = c.split(",");
                const opt = document.createElement("option");
                opt.value = id; opt.textContent = name;
                select.appendChild(opt);
            });
        } 
        // Messages des clients
        else if (data.startsWith("MSG|")) {
    		const parts = data.split("|");

		    if (parts.length >= 4) {
		        const userName = parts[2];
		        const message = parts[3];
		        appendMessage(userName, message);
		    }
		}

        // Confirmation message envoyé
        else if (data.startsWith("ADMIN_SELF|")) {
            const parts = data.split("|");

            if (parts.length >= 2) {
                appendMessage("Moi", parts[1]);
            }
        }

    };

    // Envoyer un message
    document.getElementById("chatSend").addEventListener("click", function() {
        const select = document.getElementById("chatClientSelect"); 
        const input = document.getElementById("chatInput");

        if (!select.value || input.value.trim() === "") return alert("Sélectionnez un client et écrivez un message !");
        currentClientId = select.value;

        wsAdmin.send("SEND|" + currentClientId + "|" + input.value.trim());
        console.log("Message envoyé côté admin:", input.value.trim(), "à client:", currentClientId);

        input.value = "";
    });
    //Envoyer un message en cliquant sur ENTER
    document.getElementById("chatInput").addEventListener("keydown", function (e) {
        if (e.key === "Enter") {
            e.preventDefault();
            document.getElementById("chatSend").click();
        }
    });

}

connectChatAdmin();

</script>
</body>
</html>