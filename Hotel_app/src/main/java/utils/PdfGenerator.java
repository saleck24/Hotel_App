package utils;

import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.sql.Date;
import java.time.format.DateTimeFormatter;


public class PdfGenerator {

    public static File generateReservationReceipt(
            String clientName,
            String chambreNumero,
            Date dateDebut,
            Date dateFin,
            double montant
    ) throws IOException {
    	
    	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    	String debutFormatee = dateDebut.toLocalDate().format(formatter);
    	String finFormatee = dateFin.toLocalDate().format(formatter);

        PDDocument document = new PDDocument();
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);

        PDPageContentStream content = new PDPageContentStream(document, page);

        // Date en haut
        content.beginText();
        content.setFont(PDType1Font.HELVETICA, 12);
        content.newLineAtOffset(50, 770);
        content.showText("Date : " + LocalDate.now().format(formatter));
        content.endText();

        // Titre
        content.beginText();
        content.setFont(PDType1Font.HELVETICA_BOLD, 20);
        content.newLineAtOffset(200, 700);
        content.showText("Reçu de réservation");
        content.endText();

        // Contenu
        content.beginText();
        content.setFont(PDType1Font.HELVETICA, 14);
        content.newLineAtOffset(50, 630);
        content.showText("Bonjour " + clientName + ",");
        content.newLineAtOffset(0, -30);
        content.showText("Vous avez réservé la chambre numéro " + chambreNumero);
        content.newLineAtOffset(0, -25);
        content.showText("Du " + debutFormatee + " au " + finFormatee);
        content.newLineAtOffset(0, -25);
        content.showText("Montant total : " + montant + " MRU");
        content.endText();

        content.close();

        File file = new File("recu_reservation_" + System.currentTimeMillis() + ".pdf");
        document.save(file);
        document.close();

        return file;
    }
}
