package utils;


import java.io.File;
import java.util.Properties;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.Multipart;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;

import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;


public class EmailService {

    private static final String EMAIL = System.getenv("SMTP_EMAIL");
    private static final String APP_PASSWORD =  System.getenv("SMTP_PASS");

    public static void sendReservationEmail(String to, File pdfFile) {

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(
        		props, 
        		new Authenticator() {
        			@Override
        			protected PasswordAuthentication getPasswordAuthentication() {
        				return new PasswordAuthentication(EMAIL, APP_PASSWORD);
        			}
        		}
        );
        session.setDebug(true); 
        try {
        	 Message message = new MimeMessage(session);
             message.setFrom(new InternetAddress(EMAIL));
             message.setRecipients(
                 Message.RecipientType.TO,
                 InternetAddress.parse(to)
             );
             message.setSubject("Confirmation de votre réservation - Hotel_App");

             // Texte
             MimeBodyPart textPart = new MimeBodyPart();
             textPart.setText(
                 "Bonjour chère cliente / cher client,\n\n" +
                 "Veuillez trouver le reçu de votre réservation de chambre dans le document ci-joint.\n\n" +
                 "Cordialement,\nHotel_App"
             );

             // Pièce jointe
             MimeBodyPart attachmentPart = new MimeBodyPart();
             attachmentPart.attachFile(pdfFile);

             Multipart multipart = new MimeMultipart();
             multipart.addBodyPart(textPart);
             multipart.addBodyPart(attachmentPart);

             message.setContent(multipart);

             Transport.send(message);
             System.out.println("Email envoyé avec succès");

         } catch (Exception e) {
             e.printStackTrace();
         }
     }
 }
