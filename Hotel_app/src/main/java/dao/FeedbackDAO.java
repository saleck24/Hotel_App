package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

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
}
