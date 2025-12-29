package controller;

import dao.ChambreDAO;
import model.Chambre;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;


@WebServlet("/chambreAdd")
public class ChambreAddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	 private ChambreDAO chambreDAO = new ChambreDAO();
    
    public ChambreAddServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 // Affiche le formulaire d'ajout
        request.getRequestDispatcher("/views/admin/chambreAdd.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Chambre c = new Chambre();
        c.setNumero(request.getParameter("numero"));
        c.setType(request.getParameter("type"));
        c.setPrix(Double.parseDouble(request.getParameter("prix")));
        c.setCapacite(Integer.parseInt(request.getParameter("capacite")));
        c.setStatus(request.getParameter("status"));
        c.setDescription(request.getParameter("description"));

        boolean success = chambreDAO.addChambre(c);
        if(success){
            response.sendRedirect("admin/dashboard");
        } else {
            request.setAttribute("error", "Erreur lors de l'ajout de la chambre");
            request.getRequestDispatcher("/views/admin/chambreAdd.jsp").forward(request, response);
        }
	}

}
