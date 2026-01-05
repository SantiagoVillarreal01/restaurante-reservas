package com.uce.usercases;

import java.util.Properties;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import com.uce.impl.RestaurantPolicy;
import com.uce.config.MailProps;

@ApplicationScoped
public class EmailUserCase {

    @Inject
    private RestaurantPolicy restaurantPolicy;

    @Inject
    @MailProps
    private Properties mailProps;

    public void enviarConfirmacion(String emailDestino, String reservaId) {

        Session session = Session.getInstance(mailProps, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(restaurantPolicy.email(), restaurantPolicy.password());
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(restaurantPolicy.email()));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(emailDestino)
            );
            message.setSubject("Confirmación de reserva");
            message.setText(
                "Su reserva ha sido confirmada.\n\nID de reserva: " + reservaId
            );

            Transport.send(message);

            System.out.println("Correo enviado correctamente a " + emailDestino);

        } catch (MessagingException e) {
            throw new RuntimeException("Error al enviar el correo", e);
        }
    }
    
}
