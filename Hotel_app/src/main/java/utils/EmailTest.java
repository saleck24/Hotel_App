package utils;
import java.io.File;

public class EmailTest {

    public static void main(String[] args) {
        try {
            // Crée un fichier PDF test
            File pdf = new File("test.pdf");
            if (!pdf.exists()) pdf.createNewFile();

            // Envoi de test vers ton Gmail personnel
            EmailService.sendReservationEmail("hotelapp84@gmail.com", pdf);

            System.out.println("Test d'email terminé");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
