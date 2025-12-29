<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Chambres disponibles</title>
    
<style>
body {
    font-family: Arial, sans-serif;
    background: #f4f6f8;
    margin: 0;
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
    background: #3498db;
    color: white;
    border-radius: 50%;
    display: flex;
    justify-content: center;
    align-items: center;
}

.user-name {
    font-weight: bold;
}

/* Boutons */
.btn {
    padding: 8px 14px;
    border-radius: 5px;
    border: none;
    cursor: pointer;
    font-weight: bold;
    font-size: 14px;
    text-decoration: none;
}

.btn-logout { background: #7f8c8d; color: white; }
.btn-reserver { background: #3498db; color: white; }
.btn-list { background: #2ecc71; color: white; }

.btn:hover {
    opacity: 0.85;
}

/* Titres */
.title {
    text-align: center;
    margin: 40px 0 20px;
}

/* Actions & filtres */
.table-actions {
    width: 85%;
    margin: 0 auto 15px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    gap: 10px;
}

.filter-container select,
.filter-container input {
    padding: 6px;
    border-radius: 4px;
    border: 1px solid #ccc;
}

/* Table */
.table-container {
    display: flex;
    justify-content: center;
}

table {
    width: 85%;
    background: white;
    border-collapse: collapse;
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

/* Modal */
.modal {
    display: none;
    position: fixed;
    inset: 0;
    background: rgba(0,0,0,0.6);
    z-index: 1000;
}

.modal-content {
    background: white;
    width: 420px;
    margin: 10% auto;
    padding: 20px;
    border-radius: 8px;
    position: relative;
}

.close {
    position: absolute;
    right: 15px;
    top: 10px;
    font-size: 22px;
    cursor: pointer;
}

/* Chat */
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

/* Mode réduit */
#chatContainer.minimized {
    width: 60px;
    height: 60px;
    border-radius: 50%;
    cursor: pointer;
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

/* Bouton réduire */
.chat-toggle {
    cursor: pointer;
    font-size: 18px;
}

/* Zone messages */
#chatMessages {
    flex: 1;
    padding: 8px;
    overflow-y: auto;
    background: #f9f9f9;
}

/* Input zone */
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
    cursor: pointer;
    padding: 0 14px;
    height: 34px;
    font-weight: bold;
}

.chat-input button:hover {
    background: #27ae60;
}
#chatContainer.minimized .chat-icon {
    display: flex;
}
#chatContainer.minimized .chat-header,
#chatContainer.minimized #chatMessages,
#chatContainer.minimized .chat-input {
    display: none;
}

/* Cercle icône */
.chat-icon {
 	position: absolute;
 	 inset: 0;
    font-size: 26px;
    color: white;
    display: none; /* cachée par défaut */
    justify-content: center;
    align-items: center;
    height: 100%;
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

<!-- Bouton Déconnexion -->
<div class="top-right">
    <a href="${pageContext.request.contextPath}/logout" class="btn btn-logout">
        Déconnexion
    </a>
</div>

<h2 class="title">Chambres disponibles</h2>

<!-- Bouton liste réservations -->
<div class="table-actions">
    <form action="${pageContext.request.contextPath}/client/mes-reservations" method="get">
        <button type="submit" class="btn btn-list">
            Liste des chambres réservées →
        </button>
    </form>
    <div class="filter-container">
        <label>
            Type:
            <select id="filterType" onchange="filterTable()">
                <option value="">Tous</option>
                <option value="simple">simple</option>
                <option value="double">double</option>
                <option value="suite">suite</option>
            </select>
        </label>
        <label>
            Prix min:
            <input type="number" id="filterPrixMin" oninput="filterTable()" placeholder="0">
        </label>
        <label>
            Prix max:
            <input type="number" id="filterPrixMax" oninput="filterTable()" placeholder="infinie">
        </label>
        <label>
            Capacité min:
            <input type="number" id="filterCapacite" oninput="filterTable()" placeholder="1">
        </label>
    </div>
</div>

<c:if test="${empty chambres}">
    <p style="text-align:center;">Aucune chambre disponible pour le moment.</p>
</c:if>

<div class="table-container">
<table id="chambreTable" border="1">
    <tr>
        <th>Numéro</th>
        <th>Type</th>
        <th>Prix</th>
        <th>Capacité</th>
        <th>Description</th>
        <th>Action</th>
    </tr>

    <c:forEach var="c" items="${chambres}">
        <tr>
            <td>${c.numero}</td>
            <td>${c.type}</td>
            <td>${c.prix} <small>MRU</small></td>
            <td>${c.capacite}</td>
            <td>${c.description}</td>
            <td>
                <a href="${pageContext.request.contextPath}/reservation?id=${c.id}"
				   class="btn btn-reserver"
				   onclick="return openReservationModal(this.href);">
				    Réserver
				</a>

            </td>
        </tr>
    </c:forEach>
</table>
</div>
<div id="reservationModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeReservationModal()">&times;</span>
        <div id="reservationContent">
            <!-- reservations.jsp sera chargé ici -->
        </div>
    </div>
</div>

<!-- Chat Client -->
<div id="chatContainer" class="minimized">
    <div class="chat-header">
        <span>Chat Admin</span>
        <span class="chat-toggle" onclick="toggleChat(event)">—</span>
    </div>

    <div id="chatMessages"></div>

    <div class="chat-input">
        <input id="clientInput" type="text" placeholder="Écrire un message..." />
        <button id="clientSend">Envoyer</button>

    </div>

    <!-- Icône quand réduit -->
    <div class="chat-icon">💬</div>
</div>





<script>
function openReservationModal(url) {

    fetch(url)
        .then(response => response.text())
        .then(html => {
            document.getElementById("reservationContent").innerHTML = html;
            document.getElementById("reservationModal").style.display = "block";
        })
        .catch(err => console.error("Erreur chargement réservation", err));

    return false; // ⛔ empêche la navigation
}

function closeReservationModal() {
    document.getElementById("reservationModal").style.display = "none";
}

// Fermer si clic hors modal
window.addEventListener("click", function (e) {
    const modal = document.getElementById("reservationModal");
    if (e.target === modal) {
        modal.style.display = "none";
    }
});

function filterTable() {
    const type = document.getElementById("filterType").value.trim();
    const prixMin = parseFloat(document.getElementById("filterPrixMin").value) || 0;
    const prixMax = parseFloat(document.getElementById("filterPrixMax").value) || Infinity;
    const capaciteMin = parseInt(document.getElementById("filterCapacite").value) || 0;

    const table = document.getElementById("chambreTable");
    const rows = table.getElementsByTagName("tr");

    for (let i = 1; i < rows.length; i++) {
        const cols = rows[i].getElementsByTagName("td");
        const rowType = cols[1].textContent.trim();
        const rowPrix = parseFloat(cols[2].textContent);
        const rowCap = parseInt(cols[3].textContent);

        if ((type === "" || rowType === type) &&
            rowPrix >= prixMin &&
            rowPrix <= prixMax &&
            rowCap >= capaciteMin) {
            rows[i].style.display = "";
        } else {
            rows[i].style.display = "none";
        }
    }
}
//réduire/ouvrir le chat 
const chatContainer = document.getElementById("chatContainer");

function toggleChat(e) {
    e.stopPropagation(); // empêche la réouverture automatique
    chatContainer.classList.toggle("minimized");
}

//clic sur le cercle → ouvrir
chatContainer.addEventListener("click", function () {
    if (chatContainer.classList.contains("minimized")) {
        chatContainer.classList.remove("minimized");
    }
});
//traiter les messages envoyer
function appendMessage(author, message, color = "black") {
    const box = document.getElementById("chatMessages");

    const div = document.createElement("div");
    const strong = document.createElement("b");

    strong.textContent = author + " : ";
    strong.style.color = color;

    div.appendChild(strong);
    div.appendChild(document.createTextNode(message));

    box.appendChild(div);
    box.scrollTop = box.scrollHeight;
}

//=== Chat Client ===
let wsClient = new WebSocket("ws://" + window.location.host + "${pageContext.request.contextPath}/chat");

wsClient.onopen = () => console.log("WebSocket client connecté");

wsClient.onmessage = function(e) {
    console.log("Message reçu côté client:", e.data);
    const data = e.data;

    if (data.startsWith("ADMIN|")) {
        appendMessage("Admin", data.substring(6), "red");
    }
    else if (data.startsWith("MSG|")) {
        const parts = data.split("|");
        if (parts.length >= 4) {
            appendMessage(parts[2], parts.slice(3).join("|"));
        }
    }
};

function sendClientMessage() {
    const input = document.getElementById("clientInput");
    if (!input.value.trim()) return;

    // N'envoyez QUE le texte. Le serveur sait déjà qui vous êtes grâce à la session.
    wsClient.send(input.value.trim()); 
    
    console.log("Message envoyé côté client:", input.value.trim());

    const box = document.getElementById("chatMessages");
    appendMessage("Moi", input.value.trim());
    box.scrollTop = box.scrollHeight;

    input.value = "";
}

document.getElementById("clientSend").onclick = sendClientMessage;

//envoyer message sur je clique sur ENTER
document.getElementById("clientInput").addEventListener("keydown", function (e) {
    if (e.key === "Enter") {
        e.preventDefault(); // empêche un comportement bizarre (form submit)
        sendClientMessage();
    }
});

</script>


</body>
</html>
