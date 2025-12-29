package controller;

import dao.ChambreDAO;
import model.Chambre;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;


@WebServlet("/chambreEdit")
public class ChambreEditServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
      
	private ChambreDAO chambreDAO = new ChambreDAO();
    
    public ChambreEditServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
        Chambre c = chambreDAO.getChambreById(id);
        request.setAttribute("chambre", c);
        request.getRequestDispatcher("/views/admin/chambreEdit.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 Chambre c = new Chambre();
	        c.setId(Integer.parseInt(request.getParameter("id")));
	        c.setNumero(request.getParameter("numero"));
	        c.setType(request.getParameter("type"));
	        c.setPrix(Double.parseDouble(request.getParameter("prix")));
	        c.setCapacite(Integer.parseInt(request.getParameter("capacite")));
	        c.setStatus(request.getParameter("status"));
	        c.setDescription(request.getParameter("description"));

	        boolean success = chambreDAO.updateChambre(c);
	        if (success) {
	            response.sendRedirect("admin/dashboard"); //  Retour à la liste
	        } else {
	            request.setAttribute("error", "Erreur lors de la mise à jour de la chambre");
	            request.setAttribute("chambre", c);
	            request.getRequestDispatcher("/views/admin/chambreEdit.jsp").forward(request, response);
	        }
	}

}
