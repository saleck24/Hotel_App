# Hotel_App - Application de gestion d'hôtel (JEE)

**Hotel_App** est une application web de gestion d'hôtel développée en **Java EE (JEE)** avec **JSP/Servlets** et une base de données **MySQL**. Elle permet aux administrateurs de gérer les chambres, valider les réservations, visualiser des statistiques et discuter avec les clients via un chat en temps réel.

---

## 🛠 Technologies utilisées

- **Java EE (JSP, Servlets)** pour le backend
- **HTML, CSS, JavaScript** pour le frontend
- **JSTL** pour la gestion dynamique des pages JSP
- **MySQL** pour la base de données
- **WebSocket** pour le chat en temps réel
- **Eclipse IDE** pour le développement
- **WampServer** pour MySQL local et serveur Apache

---

## ⚙️ Fonctionnalités

1. **Gestion des chambres**
   - Ajouter, modifier et supprimer des chambres
   - Visualiser toutes les chambres avec détails (numéro, type, prix, capacité, statut, description)

2. **Gestion des réservations**
   - Visualiser les réservations en attente
   - Valider les réservations directement depuis le dashboard
   - Statut des réservations : `EN_ATTENTE`, `CONFIRMEE`

3. **Statistiques**
   - Taux d’occupation
   - Revenus totaux
   - Avis clients (moyenne et nombre d'avis)

4. **Chat Admin**
   - Discussion en temps réel entre l’administrateur et les clients

5. **Sécurité**
   - Authentification et gestion des sessions

---

## 💾 Installation et utilisation

### Prérequis

- Eclipse IDE ou tout autre IDE Java EE
- Tomcat (ou serveur Java compatible)
- WampServer ou MySQL
- Git (pour cloner le projet)

### Étapes

1. **Cloner le dépôt GitHub :**

```bash
git clone https://github.com/saleck24/Hotel_App.git
cd Hotel_App

## Importer le projet dans Eclipse :
    File → Import → Existing Projects into Workspace → Sélectionner le dossier Hotel_App.

## Configurer le serveur Tomcat :
    Déployer le projet sur Tomcat depuis Eclipse.

## Base de données MySQL :
    Ouvrir phpMyAdmin
    Créer une base de données hotel_app
    Importer le fichier SQL database/hotel_app.sql (fourni dans le projet)
    Configurer DBConnection.java ou serv_projet1.php avec vos identifiants MySQL (si besoin)

## Lancer l’application :
    Accéder via http://localhost:8080/Hotel_App
    Se connecter avec un compte administrateur pour accéder au dashboard

🗂 Structure du projet
Hotel_App/
├─ src/                # Code source Java (Servlets)
├─ WebContent/         # JSP, CSS, JS, images
├─ database/           # Scripts SQL pour MySQL
├─ .gitignore          # Ignorer binaires, .class, etc.
└─ README.md

💬 Chat Admin

Chat en temps réel avec les clients via WebSocket.
Sélection du client depuis un menu déroulant.
Historique des messages conservé après déconnexion ou actualisation.