package dao;

import org.mindrot.jbcrypt.BCrypt;
import model.User;
import utils.DBConnection;
import java.sql.*;

public class UserDAO {
	
	public User login(String email, String password) {
        User user = null;
        String sql = "SELECT * FROM users WHERE email=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
            	String hashed = rs.getString("password");
            	if (BCrypt.checkpw(password, hashed)) {  // Vérifie le mot de passe
	                user = new User(
	                    rs.getInt("id"),
	                    rs.getString("nom"),
	                    rs.getString("email"),
	                    hashed,
	                    rs.getString("role")
	                );
            	}
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    public boolean register(User user) {
    	String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
    	
        String sql = "INSERT INTO users(nom,email,password,role) VALUES(?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getNom());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, hashedPassword); // pour l'instant mot de passe en clair
            stmt.setString(4, user.getRole());

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
	
}
