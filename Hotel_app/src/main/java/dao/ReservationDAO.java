package dao;

import model.Reservation;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {
	
	/* Enregistrer une réservation */
	public boolean save(Reservation r) {
	    String sqlInsert = "INSERT INTO reservations (user_id, chambre_id, date_debut, date_fin, statut, total) "
	                     + "VALUES (?, ?, ?, ?, ?, ?)";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sqlInsert)) {

	        ps.setInt(1, r.getUserId());
	        ps.setInt(2, r.getChambreId());
	        ps.setDate(3, r.getDateDebut());
	        ps.setDate(4, r.getDateFin());
	        ps.setString(5, r.getStatut()); // doit déjà être "confirmée"
	        ps.setDouble(6, r.getTotal());   // valeur calculée dans le Servlet

	        return ps.executeUpdate() > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return false;
	}


    /* Réservations d’un client */
    public List<Reservation> findByUser(int userId) {
        List<Reservation> list = new ArrayList<>();

        String sql = "SELECT r.*, c.numero AS chambreNumero, c.type AS chambreType, c.prix AS prix, " + 
        			" EXISTS ( SELECT 1 FROM feedback f WHERE f.reservation_id = r.id) AS hasFeedback "
        			+ "FROM reservations r " +
	                "JOIN chambres c ON r.chambre_id = c.id " +
	                "WHERE r.user_id = ? " +
	                "ORDER BY r.created_at ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Reservation r = new Reservation();
                r.setId(rs.getInt("id"));
                r.setUserId(rs.getInt("user_id"));
                r.setChambreId(rs.getInt("chambre_id"));
                r.setDateDebut(rs.getDate("date_debut"));
                r.setDateFin(rs.getDate("date_fin"));
                r.setTotal(rs.getDouble("total"));
                r.setStatut(rs.getString("statut"));
                r.setChambreNumero(rs.getString("chambreNumero"));
                r.setChambreType(rs.getString("chambreType"));
                
                // mettre l'avis
                r.setHasFeedback(rs.getBoolean("hasFeedback"));

                list.add(r);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /* Toutes les réservations (admin) */
    public List<Reservation> findAll() {
        List<Reservation> list = new ArrayList<>();
        String sql = "SELECT r.id, r.user_id, r.chambre_id, r.date_debut, r.date_fin, r.total, r.statut, " +
                     "c.numero AS chambreNumero, c.type AS chambreType " +
                     "FROM reservations r " +
                     "LEFT JOIN chambres c ON r.chambre_id = c.id " +
                     "ORDER BY r.date_debut DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Reservation r = new Reservation();
                r.setId(rs.getInt("id"));
                r.setUserId(rs.getInt("user_id"));
                r.setChambreId(rs.getInt("chambre_id"));
                r.setDateDebut(rs.getDate("date_debut"));
                r.setDateFin(rs.getDate("date_fin"));
                r.setTotal(rs.getDouble("total"));
                r.setStatut(rs.getString("statut").trim().toUpperCase());
                r.setChambreNumero(rs.getString("chambreNumero"));
                r.setChambreType(rs.getString("chambreType"));
                list.add(r);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int findChambreIdByReservation(int reservationId) {
        String sql = "SELECT chambre_id FROM reservations WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, reservationId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("chambre_id");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    public boolean delete(int reservationId) {
        String sql = "DELETE FROM reservations WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, reservationId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean updateStatus(int reservationId, String statut) {
        String sql = "UPDATE reservations SET statut = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, statut);
            ps.setInt(2, reservationId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public double getTotalRevenue() {
        double total = 0;
        String sql = "SELECT SUM(total) FROM reservations WHERE statut = 'CONFIRMEE'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                total = rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }
    
    public Reservation findById(int reservationId) {

        Reservation r = null;

        String sql = """
            SELECT 
                r.id,
                r.user_id,
                r.chambre_id,
                r.date_debut,
                r.date_fin,
                r.total,
                r.statut,
                u.nom AS clientNom,
                u.email AS clientEmail,
                c.numero AS chambreNumero,
                c.type AS chambreType
            FROM reservations r
            JOIN users u ON r.user_id = u.id
            JOIN chambres c ON r.chambre_id = c.id
            WHERE r.id = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, reservationId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                r = new Reservation();

                r.setId(rs.getInt("id"));
                r.setUserId(rs.getInt("user_id"));
                r.setChambreId(rs.getInt("chambre_id"));
                r.setDateDebut(rs.getDate("date_debut"));
                r.setDateFin(rs.getDate("date_fin"));
                r.setTotal(rs.getDouble("total"));
                r.setStatut(rs.getString("statut"));

                r.setClientNom(rs.getString("clientNom"));
                r.setClientEmail(rs.getString("clientEmail"));
                r.setChambreNumero(rs.getString("chambreNumero"));
                r.setChambreType(rs.getString("chambreType"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return r;
    }

    // Méthode pour récupérer toutes les réservations d'une chambre
    public List<Reservation> findByChambre(int chambreId) {
        List<Reservation> reservations = new ArrayList<>();
        String sql = "SELECT r.id, r.chambre_numero, r.chambre_type, r.date_debut, r.date_fin, r.total, r.statut, r.has_feedback " +
                     "FROM reservations r WHERE r.chambre_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, chambreId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Reservation r = new Reservation();
                r.setId(rs.getInt("id"));
                r.setChambreNumero(rs.getString("chambre_numero"));
                r.setChambreType(rs.getString("chambre_type"));
                r.setDateDebut(rs.getDate("date_debut"));
                r.setDateFin(rs.getDate("date_fin"));
                r.setTotal(rs.getDouble("total"));
                r.setStatut(rs.getString("statut"));
                r.setHasFeedback(rs.getBoolean("has_feedback"));
                reservations.add(r);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return reservations;
    }
    
    public void setHasFeedback(int reservationId, boolean hasFeedback) {
        String sql = "UPDATE reservations SET has_feedback = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBoolean(1, hasFeedback);
            stmt.setInt(2, reservationId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}

