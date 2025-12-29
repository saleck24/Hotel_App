package controller;
import dao.ChambreDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Chambre;

import java.io.IOException;
import java.util.List;


@WebServlet("/client/chambres")
public class ClientChambreServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	private ChambreDAO chambreDAO = new ChambreDAO();
	
    public ClientChambreServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<Chambre> chambres = chambreDAO.getChambresDisponibles();
		
		 System.out.println("Nombre de chambres disponibles = " + chambres.size());
		 
		request.setAttribute("chambres", chambres);
        request.getRequestDispatcher("/views/client/chambres.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
