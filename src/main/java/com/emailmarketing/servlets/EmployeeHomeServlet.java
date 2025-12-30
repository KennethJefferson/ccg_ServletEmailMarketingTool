package com.emailmarketing.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * EmployeeHomeServlet - Displays the employee dashboard with personalized greeting.
 *
 * This servlet:
 * - Retrieves employee name from HttpSession
 * - Displays personalized welcome message
 * - Provides navigation to send emails
 *
 * URL Mapping: /Employee
 * Method: GET, POST
 *
 * Note: Since servlets cannot directly render HTML files with dynamic content,
 * we generate the entire HTML response programmatically.
 *
 * @author Email Marketing Tool
 * @version 1.0
 */
@WebServlet("/Employee")
public class EmployeeHomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Handles GET requests - displays employee home page.
     *
     * @param request  The HttpServletRequest
     * @param response The HttpServletResponse
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    /**
     * Handles POST requests - same as GET.
     *
     * @param request  The HttpServletRequest
     * @param response The HttpServletResponse
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    /**
     * Common method to process both GET and POST requests.
     * Generates the employee home page with session-based personalization.
     *
     * @param request  The HttpServletRequest
     * @param response The HttpServletResponse
     */
    private void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get session and retrieve username
        HttpSession session = request.getSession(false);  // false = don't create if doesn't exist
        String username = "Employee";  // Default value

        if (session != null) {
            Object usernameObj = session.getAttribute("username");
            if (usernameObj != null) {
                username = (String) usernameObj;
            }
        }

        // Generate complete HTML page
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("    <title>ABC Company - Employee Home</title>");
        out.println("    <link rel='stylesheet' type='text/css' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");

        // Header Section
        out.println("    <div id='head'>");
        out.println("        <h1>");
        out.println("            <span style='color: red;'>A</span>");
        out.println("            <span style='color: yellow;'>B</span>");
        out.println("            <span style='color: green;'>C</span>");
        out.println("            <span style='color: white;'> - Email Marketing Tool</span>");
        out.println("        </h1>");
        out.println("    </div>");

        // Navigation Section
        out.println("    <nav id='navi'>");
        out.println("        <span class='m1'><a href='Employee'>Home</a></span>");
        out.println("        <span class='m2'><a href='email.html'>Send Emails</a></span>");
        out.println("        <span class='m3'><a href='index.html'>Logout</a></span>");
        out.println("    </nav>");

        // Main Content Section
        out.println("    <div id='mainpage'>");
        out.println("        <div class='dashboard-content'>");
        out.println("            <h2 class='employee-greeting'>Hello " + username + "!</h2>");
        out.println("            <p>Welcome to your Employee Dashboard. You can send marketing emails to clients from here.</p>");

        // Action Cards
        out.println("            <div class='admin-actions' style='margin-top: 30px;'>");
        out.println("                <div class='action-card'>");
        out.println("                    <h3>Send Marketing Emails</h3>");
        out.println("                    <p>Compose and send promotional emails about technology trends and company updates to clients.</p>");
        out.println("                    <a href='email.html' class='btn-action'>Send Email</a>");
        out.println("                </div>");
        out.println("            </div>");

        // Info Section
        out.println("            <div class='info-section' style='margin-top: 30px;'>");
        out.println("                <h3>Your Responsibilities</h3>");
        out.println("                <ul>");
        out.println("                    <li>Send promotional emails to clients</li>");
        out.println("                    <li>Promote technology trends</li>");
        out.println("                    <li>Share company updates and announcements</li>");
        out.println("                    <li>Follow email marketing best practices</li>");
        out.println("                </ul>");
        out.println("            </div>");

        out.println("        </div>");
        out.println("    </div>");

        // Footer Section
        out.println("    <div id='footer'>");
        out.println("        <p>&copy; 2024 ABC Company - Email Marketing Tool</p>");
        out.println("    </div>");

        out.println("</body>");
        out.println("</html>");
    }
}
