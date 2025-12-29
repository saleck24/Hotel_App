package controller;

import dao.ReservationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Reservation;
import model.User;

import java.io.IOException;
import java.util.List;


@WebServlet("/client/mes-reservations")
public class MesReservationsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	 private ReservationDAO reservationDAO = new ReservationDAO();
	 
    public MesReservationsServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        System.out.println("User ID : " + user.getId());

        List<Reservation> reservations = reservationDAO.findByUser(user.getId());
        request.setAttribute("reservations", reservations);
        request.getRequestDispatcher("/views/client/mes-reservations.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
