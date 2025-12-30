package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import utils.DBConnection;

public class FeedbackDAO {

    /* Nombre total d'avis */
    public int countAll() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM feedback";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    /* Moyenne des notes */
    public double getAverageRating() {
        double avg = 0;
        String sql = "SELECT AVG(note) FROM feedback";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                avg = rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return Math.round(avg * 10.0) / 10.0; // arrondi 1 décimale
    }
    public void addFeedback(int reservationId, int note, String commentaire) {
        String sql = "INSERT INTO feedback (reservation_id, note, commentaire, date_feedback) VALUES (?, ?, ?, NOW())";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, reservationId);
            stmt.setInt(2, note);
            stmt.setString(3, commentaire);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
