package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import dao.UserDAO;
import model.User;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	private UserDAO userDAO = new UserDAO();
    
    public RegisterServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("views/auth/register.jsp").forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String nom = request.getParameter("nom");
	        String email = request.getParameter("email");
	        String password = request.getParameter("password");

	        User user = new User();
	        user.setNom(nom);
	        user.setEmail(email);
	        user.setPassword(password);
	        user.setRole("client"); // rôle par défaut

	        boolean success = userDAO.register(user);

	        if (success) {
	            response.sendRedirect("login");
	        } else {
	            request.setAttribute("error", "Erreur lors de l'inscription");
	            request.getRequestDispatcher("views/auth/register.jsp").forward(request, response);
	        }
	}

}
