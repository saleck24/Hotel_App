package controller;
import dao.ReservationDAO;
import dao.ChambreDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;


@WebServlet("/reservation-cancel")
public class ReservationCancelServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	private ReservationDAO reservationDAO = new ReservationDAO();
    private ChambreDAO chambreDAO = new ChambreDAO();
    
    public ReservationCancelServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 HttpSession session = request.getSession(false);
	        if (session == null || session.getAttribute("user") == null) {
	            response.sendRedirect(request.getContextPath() + "/login");
	            return;
	        }

	        int reservationId = Integer.parseInt(request.getParameter("reservationId"));

	        // Récupérer l'id de la chambre liée à la réservation
	        int chambreId = reservationDAO.findChambreIdByReservation(reservationId);

	        reservationDAO.updateStatus(reservationId, "ANNULEE");
	        // Supprimer la réservation
	        reservationDAO.delete(reservationId);

	        // Remettre la chambre en "disponible"
	        chambreDAO.updateStatus(chambreId, "disponible");

	        // 4️⃣ Revenir à la liste
	        response.sendRedirect(request.getContextPath() + "/client/mes-reservations");
	    }


}
