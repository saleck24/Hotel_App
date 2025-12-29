package websocket;

import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import jakarta.servlet.http.HttpSession;
import jakarta.websocket.server.*;
import model.User;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@ServerEndpoint(
    value = "/chat",
    configurator = ChatSocket.ChatConfigurator.class
)
public class ChatSocket {

    // Tous les IDs sont String maintenant
    private static final Map<String, Session> clients = new ConcurrentHashMap<>();
    private static final Map<String, String> clientNames = new ConcurrentHashMap<>();
    private static final Set<Session> admins = ConcurrentHashMap.newKeySet();

    /* ================= CONFIGURATOR ================= */
    public static class ChatConfigurator extends ServerEndpointConfig.Configurator {
        @Override
        public void modifyHandshake(ServerEndpointConfig config, HandshakeRequest request, HandshakeResponse response) {
            HttpSession httpSession = (HttpSession) request.getHttpSession();
            config.getUserProperties().put("httpSession", httpSession);
        }
    }

    /* ================= OPEN ================= */
    @OnOpen
    public void onOpen(Session session, EndpointConfig config) {
        HttpSession httpSession = (HttpSession) config.getUserProperties().get("httpSession");

        if (httpSession == null || httpSession.getAttribute("user") == null) {
            try { session.close(); } catch (Exception e) {}
            return;
        }
        

        User user = (User) httpSession.getAttribute("user");
        
        String userId = String.valueOf(user.getId());
        session.getUserProperties().put("userId", userId);
        session.getUserProperties().put("userName", user.getNom());
        session.getUserProperties().put("role", user.getRole());
        
        System.out.println("=== Connexion ===");
        System.out.println("User connected: " + user.getNom() + " | Role: " + user.getRole() + " | ID: " + userId);
        
        if ("admin".equals(user.getRole())) {
            admins.add(session);
            sendClientsList(session);
            System.out.println("Admin connecté");
        } else {
            clients.put(userId, session);
            clientNames.put(userId, user.getNom());
            System.out.println("Client connecté : " + user.getNom());
            notifyAdminsClientsList();
        }
    }

    /* ================= MESSAGE ================= */
    @OnMessage
    public void onMessage(String message, Session session) {
    	System.out.println("=== Nouveau message ===");
        String role = (String) session.getUserProperties().get("role");
        String userId = (String) session.getUserProperties().get("userId");
        String userName = (String) session.getUserProperties().get("userName");
        System.out.println("De: " + userName + " (" + role + ")");
        System.out.println("Message brut: " + message);

        try {
            if ("client".equals(role)) {
                // Message client → tous les admins
                for (Session admin : admins) {
                	 System.out.println("Envoi au admin: " + message);
                    send(admin, "MSG|" + userId + "|" + userName + "|" + message);
                }
            } else if ("admin".equals(role)) {
                // Message admin → client
                if (!message.startsWith("SEND|")) return;

                String[] parts = message.split("\\|", 3);
                if (parts.length < 3) {
                	System.out.println("Format message admin incorrect !");
                	return;
                }

                String clientId = parts[1];
                String msg = parts[2];
                System.out.println("Envoi au client " + clientId + ": " + msg);

                Session clientSession = clients.get(clientId);
                if (clientSession != null && clientSession.isOpen()) {
                    send(clientSession, "ADMIN|" + msg); // message pour le client
                    System.out.println("Message envoyé avec succès au client.");
                }else {
                    System.out.println("Client introuvable ou session fermée !");
                }

                // Affichage côté admin
                send(session, "ADMIN_SELF|" + msg + "|" + clientId);
            }else {
                System.out.println("Message admin ignoré car format invalide.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* ================= CLOSE ================= */
    @OnClose
    public void onClose(Session session) {
        String role = (String) session.getUserProperties().get("role");
        String userId = (String) session.getUserProperties().get("userId");
        String userName = (String) session.getUserProperties().get("userName");
        System.out.println("=== Déconnexion ===");
        System.out.println("User disconnected: " + userName + " (" + role + ")");

        if ("admin".equals(role)) {
            admins.remove(session);
        } else if (userId != null) {
            clients.remove(userId);
            clientNames.remove(userId);
            notifyAdminsClientsList();
        }
    }

    /* ================= UTILS ================= */
    private void notifyAdminsClientsList() {
        for (Session admin : admins) sendClientsList(admin);
    }

    private void sendClientsList(Session admin) {
        StringBuilder sb = new StringBuilder("CLIENTS|");
        clientNames.forEach((id, name) -> sb.append(id).append(",").append(name).append(";"));
        send(admin, sb.toString());
    }

    private void send(Session s, String msg) {
        try { s.getBasicRemote().sendText(msg); } catch (Exception e) { e.printStackTrace(); }
    }
}
