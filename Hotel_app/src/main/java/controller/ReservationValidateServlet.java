package controller;

import dao.ChambreDAO;
import dao.ReservationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import model.Reservation;
import utils.EmailService;
import utils.PdfGenerator;

import java.io.File;
import java.io.IOException;

@WebServlet("/reservation-validate")
public class ReservationValidateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ReservationDAO reservationDAO = new ReservationDAO();
    private ChambreDAO chambreDAO = new ChambreDAO();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int reservationId = Integer.parseInt(request.getParameter("reservationId"));
        int chambreId = reservationDAO.findChambreIdByReservation(reservationId);

        if (chambreId != 0) {

            // confirmer la réservation
            reservationDAO.updateStatus(reservationId, "CONFIRMEE");

            // mettre la chambre en OCCUPEE
            chambreDAO.updateStatus(chambreId, "OCCUPEE");

            // récupérer toutes les infos nécessaires
            Reservation reservation = reservationDAO.findById(reservationId);

            if (reservation != null) {
                try {
                    // générer le PDF
                    File pdf = PdfGenerator.generateReservationReceipt(
                            reservation.getClientNom(),
                            reservation.getChambreNumero(),
                            reservation.getDateDebut(),
                            reservation.getDateFin(),
                            reservation.getTotal()
                    );

                    // envoyer l'email
                    EmailService.sendReservationEmail(reservation.getClientEmail(), pdf
                            //
                           
                    );

                } catch (Exception e) {
                    e.printStackTrace(); // log en cas d’erreur
                }
            }
        }

        // redirection finale
        response.sendRedirect(request.getContextPath() + "/admin/dashboard");
    }
}
