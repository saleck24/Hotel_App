package controller;

import dao.ChambreDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;


@WebServlet("/chambreDelete")
public class ChambreDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private ChambreDAO chambreDAO = new ChambreDAO();
    
    public ChambreDeleteServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
        chambreDAO.deleteChambre(id);
        response.sendRedirect("admin/dashboard");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
