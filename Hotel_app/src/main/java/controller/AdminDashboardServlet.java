package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Reservation;

import java.io.IOException;
import java.util.List;

import dao.ChambreDAO;
import dao.FeedbackDAO;
import dao.ReservationDAO;


@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private ReservationDAO reservationDAO = new ReservationDAO();
    private ChambreDAO chambreDAO = new ChambreDAO();
    FeedbackDAO feedbackDAO = new FeedbackDAO();
       
    
    public AdminDashboardServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Récupérer toutes les chambres dans une liste
        request.setAttribute("chambres", chambreDAO.getAllChambres());

        // Récupérer toutes les réservations
        List<Reservation> reservations = reservationDAO.findAll();
        
        int totalChambres = chambreDAO.countAll();
        int chambresOccupees = chambreDAO.countOccupees();

        int tauxOccupation = 0;
        if (totalChambres > 0) {
            tauxOccupation = (int)((double) chambresOccupees / totalChambres * 100);
        }

        double revenuTotal = reservationDAO.getTotalRevenue();
        double noteMoyenne = feedbackDAO.getAverageRating();
        int totalAvis = feedbackDAO.countAll();

        request.setAttribute("tauxOccupation", tauxOccupation);
        request.setAttribute("revenuTotal", revenuTotal);
        request.setAttribute("noteMoyenne", noteMoyenne);
        request.setAttribute("totalAvis", totalAvis);
        request.setAttribute("reservations", reservations);
        // Envoyer à la JSP
        request.getRequestDispatcher("/views/admin/dashboard.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
