
package Controller;

import java.io.IOException;
import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import jakarta.activation.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SvEnviarcorreos")
public class SvEnviarcorreos extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Parámetros del formulario
        String to = request.getParameter("destinario"); 
        String subject = request.getParameter("asunto"); 
        String messageText = request.getParameter("mensaje");

        // Credenciales del remitente
        final String username = "jvanegasmunoz569@gmail.com"; // correo
        final String password = "pgpy kbii vvnx vowa";       // contraseña 

        // Configuración del servidor SMTP (ejemplo: Gmail)
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // Crear sesión
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            // Crear mensaje
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setSubject(subject);
            message.setText(messageText);

            // Parte del cuerpo (texto plano o HTML)
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText(messageText, "utf-8");

            // Si quieres adjuntar un archivo (ejemplo)
            // MimeBodyPart attachment = new MimeBodyPart();
            // DataSource source = new FileDataSource("C:/ruta/archivo.pdf");
            // attachment.setDataHandler(new DataHandler(source));
            // attachment.setFileName("archivo.pdf");

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(textPart);
            // multipart.addBodyPart(attachment); // si agregas adjunto

            message.setContent(multipart);

            // Enviar mensaje
            Transport.send(message);

            response.getWriter().println("Correo enviado correctamente.");

        } catch (MessagingException e) {
            throw new ServletException("Error al enviar correo", e);
        }
    }
}
