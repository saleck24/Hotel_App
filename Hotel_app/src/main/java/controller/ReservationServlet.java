package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Reservation;
import model.User;
import utils.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

//import dao.ChambreDAO;
import dao.ReservationDAO;


@WebServlet("/reservation")
public class ReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	private ReservationDAO reservationDAO = new ReservationDAO();
    //private ChambreDAO chambreDAO = new ChambreDAO();
    
    public ReservationServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return; // pas de session => redirection vers login
        }
        
		int chambreId = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("chambreId", chambreId);
        request.getRequestDispatcher("views/client/reservations.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		User user = (session != null) ? (User) session.getAttribute("user") : null;
		if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return; // pas de session => redirection vers login
        }


        int chambreId = Integer.parseInt(request.getParameter("chambreId"));
        Date debut = Date.valueOf(request.getParameter("dateDebut"));
        Date fin = Date.valueOf(request.getParameter("dateFin"));

     // Récupérer le prix de la chambre depuis la DB
        double prixParNuit = 0;
        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT prix FROM chambres WHERE id = ?")) {
            ps.setInt(1, chambreId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    prixParNuit = rs.getDouble("prix");
                } else {
                    throw new SQLException("Chambre introuvable");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Calculer nombre de jours
        long diffMillis = fin.getTime() - debut.getTime();
        long nombreJours = (diffMillis / (1000 * 60 * 60 * 24)) + 1;

        double total = prixParNuit * nombreJours;

        // Créer la réservation avec le total
        Reservation r = new Reservation();
        r.setUserId(user.getId());
        r.setChambreId(chambreId);
        r.setDateDebut(debut);
        r.setDateFin(fin);
        r.setTotal(total);   
        r.setStatut("EN_ATTENTE");

        // Enregistrer
        reservationDAO.save(r);


        response.sendRedirect(request.getContextPath() + "/client/mes-reservations");
    }

}
