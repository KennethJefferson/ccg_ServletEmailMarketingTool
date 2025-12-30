package com.emailmarketing.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * EmailSenderServlet - Handles sending emails via Gmail SMTP.
 *
 * This servlet:
 * - Receives email composition data from form
 * - Configures SMTP connection to Gmail
 * - Authenticates with Gmail credentials
 * - Sends email using Java Mail API
 * - Shows success/error status
 *
 * URL Mapping: /EmailSender
 * Method: POST
 *
 * Prerequisites:
 * - javax.mail.jar and activation.jar in WEB-INF/lib
 * - Gmail account with App Password (for 2FA) or "Less secure apps" enabled
 *
 * @author Email Marketing Tool
 * @version 1.0
 */
@WebServlet("/EmailSender")
public class EmailSenderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Email configuration - UPDATE THESE VALUES
    // Use your Gmail address and App Password (not regular password)
    private static final String SENDER_EMAIL = "your.email@gmail.com";  // Change this
    private static final String SENDER_PASSWORD = "your-app-password";   // Change this - Use App Password!

    // SMTP Configuration for Gmail
    private static final String SMTP_HOST = "smtp.gmail.com";
    private static final String SMTP_PORT = "465";  // SSL port
    private static final String SOCKET_FACTORY_PORT = "465";
    private static final String SOCKET_FACTORY_CLASS = "javax.net.ssl.SSLSocketFactory";

    /**
     * Handles POST requests for sending emails.
     *
     * @param request  The HttpServletRequest containing email form data
     * @param response The HttpServletResponse for sending result page
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get form parameters
        String receiver = request.getParameter("eid");  // Recipient email
        String subject = request.getParameter("sub");   // Email subject
        String content = request.getParameter("bdy");   // Email body

        try {
            // Configure SMTP properties
            Properties props = new Properties();
            props.put("mail.smtp.host", SMTP_HOST);
            props.put("mail.smtp.socketFactory.port", SOCKET_FACTORY_PORT);
            props.put("mail.smtp.socketFactory.class", SOCKET_FACTORY_CLASS);
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.port", SMTP_PORT);
            props.put("mail.smtp.ssl.enable", "true");
            props.put("mail.debug", "true");  // Enable debug mode for troubleshooting

            // Create session with authentication
            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(SENDER_EMAIL, SENDER_PASSWORD);
                }
            });

            // Compose the email message
            MimeMessage message = new MimeMessage(session);

            // Set From address
            message.setFrom(new InternetAddress(SENDER_EMAIL));

            // Set To address (recipient)
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(receiver));

            // Set email subject
            message.setSubject(subject);

            // Set email body content
            message.setText(content);

            // Send the email
            Transport.send(message);

            // Email sent successfully - show success page
            out.println("<!DOCTYPE html>");
            out.println("<html><head>");
            out.println("<title>Email Sent</title>");
            out.println("<link rel='stylesheet' type='text/css' href='css/style.css'>");
            out.println("</head><body>");
            out.println("<div id='mainpage' style='top: 0; min-height: 100vh;'>");
            out.println("<div class='email-container' style='margin-top: 100px; text-align: center;'>");
            out.println("<div class='success-message'>");
            out.println("<h2>Email Sent Successfully!</h2>");
            out.println("<p><strong>To:</strong> " + receiver + "</p>");
            out.println("<p><strong>Subject:</strong> " + subject + "</p>");
            out.println("</div>");
            out.println("<br><br>");
            out.println("<a href='email.html' class='go-back-link'>Send Another Email</a>");
            out.println("</div></div></body></html>");

        } catch (MessagingException e) {
            // Email sending failed - show error page with details
            out.println("<!DOCTYPE html>");
            out.println("<html><head>");
            out.println("<title>Email Failed</title>");
            out.println("<link rel='stylesheet' type='text/css' href='css/style.css'>");
            out.println("</head><body>");
            out.println("<div id='mainpage' style='top: 0; min-height: 100vh;'>");
            out.println("<div class='email-container' style='margin-top: 100px; text-align: center;'>");
            out.println("<div class='error-message'>");
            out.println("<h2>Failed to Send Email</h2>");
            out.println("<p>An error occurred while sending the email.</p>");
            out.println("<p style='font-size: 12px;'>Error: " + e.getMessage() + "</p>");
            out.println("</div>");
            out.println("<div class='info-section' style='margin-top: 20px; text-align: left;'>");
            out.println("<h3>Troubleshooting Tips:</h3>");
            out.println("<ul>");
            out.println("<li>Check that sender email and App Password are correct in EmailSenderServlet.java</li>");
            out.println("<li>For Gmail with 2FA, use an App Password (not your regular password)</li>");
            out.println("<li>Ensure 'Less secure apps' is enabled if not using App Password</li>");
            out.println("<li>Check your internet connection</li>");
            out.println("<li>Verify the recipient email address is valid</li>");
            out.println("</ul>");
            out.println("</div>");
            out.println("<br>");
            out.println("<a href='email.html' class='go-back-link'>Go Back</a>");
            out.println("</div></div></body></html>");

            // Print stack trace for debugging
            e.printStackTrace();

        } catch (Exception e) {
            // General exception - show error page
            out.println("<!DOCTYPE html>");
            out.println("<html><head>");
            out.println("<title>Error</title>");
            out.println("<link rel='stylesheet' type='text/css' href='css/style.css'>");
            out.println("</head><body>");
            out.println("<div id='mainpage' style='top: 0; min-height: 100vh;'>");
            out.println("<div class='email-container' style='margin-top: 100px; text-align: center;'>");
            out.println("<div class='error-message'>");
            out.println("<h2>System Error</h2>");
            out.println("<p>An unexpected error occurred.</p>");
            out.println("<p style='font-size: 12px;'>Error: " + e.getMessage() + "</p>");
            out.println("</div>");
            out.println("<br>");
            out.println("<a href='email.html' class='go-back-link'>Go Back</a>");
            out.println("</div></div></body></html>");

            e.printStackTrace();
        }
    }

    /**
     * Handles GET requests - redirects to email composition page.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("email.html");
    }
}
