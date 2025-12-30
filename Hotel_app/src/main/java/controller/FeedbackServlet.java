package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import dao.FeedbackDAO;
import dao.ReservationDAO;


@WebServlet("/feedback/add")
public class FeedbackServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private FeedbackDAO feedbackDAO = new FeedbackDAO();
	private ReservationDAO reservationDAO = new ReservationDAO();
	
    public FeedbackServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.sendRedirect(request.getContextPath() + "/client/mes-reservations");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 HttpSession session = request.getSession(false);
	        if (session == null || session.getAttribute("user") == null) {
	            response.sendRedirect(request.getContextPath() + "/login");
	            return;
	        }

	        try {
	            int reservationId = Integer.parseInt(request.getParameter("reservationId"));
	            int note = Integer.parseInt(request.getParameter("note"));
	            String commentaire = request.getParameter("commentaire");
	            
	            // Créer un feedback
	            feedbackDAO.addFeedback(reservationId, note, commentaire);
	            
	            // Mettre à jour la réservation pour indiquer qu'elle a un feedback
	            reservationDAO.setHasFeedback(reservationId, true);


	            // Rediriger vers mes réservations
	            response.sendRedirect(request.getContextPath() + "/client/mes-reservations");

	        } catch (Exception e) {
	            e.printStackTrace();
	            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Erreur lors de l'ajout du feedback");
	        }
	}

}
