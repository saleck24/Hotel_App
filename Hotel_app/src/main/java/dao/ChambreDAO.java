package dao;

import model.Chambre;
import utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChambreDAO {

    public List<Chambre> getAllChambres() {
        List<Chambre> list = new ArrayList<>();
        String sql = "SELECT * FROM chambres";
        try (Connection conn = DBConnection.getConnection();
        	 PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Chambre c = new Chambre();
                c.setId(rs.getInt("id"));
                c.setNumero(rs.getString("numero"));
                c.setType(rs.getString("type"));
                c.setPrix(rs.getDouble("prix"));
                c.setCapacite(rs.getInt("capacite"));
                c.setStatus(rs.getString("status"));
                c.setDescription(rs.getString("description"));
                list.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean addChambre(Chambre c) {
        String sql = "INSERT INTO chambres(numero,type,prix,capacite,status,description) VALUES(?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getNumero());
            stmt.setString(2, c.getType());
            stmt.setDouble(3, c.getPrix());
            stmt.setInt(4, c.getCapacite());
            stmt.setString(5, c.getStatus());
            stmt.setString(6, c.getDescription());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateChambre(Chambre c) {
        String sql = "UPDATE chambres SET numero=?, type=?, prix=?, capacite=?, status=?, description=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getNumero());
            stmt.setString(2, c.getType());
            stmt.setDouble(3, c.getPrix());
            stmt.setInt(4, c.getCapacite());
            stmt.setString(5, c.getStatus());
            stmt.setString(6, c.getDescription());
            stmt.setInt(7, c.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteChambre(int id) {
        String sql = "DELETE FROM chambres WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Chambre getChambreById(int id) {
        Chambre c = null;
        String sql = "SELECT * FROM chambres WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                c = new Chambre();
                c.setId(rs.getInt("id"));
                c.setNumero(rs.getString("numero"));
                c.setType(rs.getString("type"));
                c.setPrix(rs.getDouble("prix"));
                c.setCapacite(rs.getInt("capacite"));
                c.setStatus(rs.getString("status"));
                c.setDescription(rs.getString("description"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return c;
    }
    
    public List<Chambre> getChambresDisponibles() {
        List<Chambre> list = new ArrayList<>();
        String sql = "SELECT * FROM chambres WHERE status = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

          
            stmt.setString(1, "disponible");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Chambre c = new Chambre();
                    c.setId(rs.getInt("id"));
                    c.setNumero(rs.getString("numero"));
                    c.setType(rs.getString("type"));
                    c.setPrix(rs.getDouble("prix"));
                    c.setCapacite(rs.getInt("capacite"));
                    c.setStatus(rs.getString("status"));
                    c.setDescription(rs.getString("description"));
                    list.add(c);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Méthode pour mettre à jour le statut d'une chambre
    public boolean updateStatus(int chambreId, String status) {
        String sql = "UPDATE chambres SET status = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, chambreId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public int countAll() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM chambres";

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
    
    public int countOccupees() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM chambres WHERE status = 'OCCUPEE'";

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


}
