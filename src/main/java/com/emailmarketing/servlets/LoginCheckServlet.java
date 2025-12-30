package com.emailmarketing.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * LoginCheckServlet - Handles user authentication for both Admin and Employee logins.
 *
 * This servlet:
 * - Validates admin credentials (hardcoded: admin/admin@123)
 * - Validates employee credentials against MySQL database
 * - Creates HttpSession for authenticated users
 * - Redirects to appropriate dashboard based on role
 *
 * URL Mapping: /LoginCheck
 * Method: POST
 *
 * @author Email Marketing Tool
 * @version 1.0
 */
@WebServlet("/LoginCheck")
public class LoginCheckServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Database configuration - UPDATE THESE VALUES
    private static final String DB_URL = "jdbc:mysql://localhost:3306/email";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";  // Change to your MySQL password

    // Admin credentials - hardcoded as per course requirements
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin@123";

    /**
     * Handles POST requests for login authentication.
     *
     * @param request  The HttpServletRequest containing login form data
     * @param response The HttpServletResponse for sending redirect or error
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get form parameters
        String user = request.getParameter("n1");  // Username/Email
        String pass = request.getParameter("p1");  // Password

        try {
            // Check for Admin login first
            if (user.equals(ADMIN_USERNAME) && pass.equals(ADMIN_PASSWORD)) {
                // Admin authenticated - redirect to admin panel
                response.sendRedirect("admin.html");
                return;
            }

            // Check for Employee login in database
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            Statement stm = con.createStatement();

            // Query to get login credentials and employee name
            String query = "SELECT login, password, emp_name FROM emprecord";
            ResultSet rst = stm.executeQuery(query);

            boolean isValidLogin = false;
            String employeeName = "";

            // Iterate through results to find matching credentials
            while (rst.next()) {
                String dbLogin = rst.getString(1);    // login column
                String dbPassword = rst.getString(2); // password column
                String dbName = rst.getString(3);     // emp_name column

                if (user.equals(dbLogin) && pass.equals(dbPassword)) {
                    isValidLogin = true;
                    employeeName = dbName;
                    break;
                }
            }

            // Close database resources
            rst.close();
            stm.close();
            con.close();

            if (isValidLogin) {
                // Employee authenticated - create session and redirect
                HttpSession session = request.getSession();
                session.setAttribute("username", employeeName);
                response.sendRedirect("Employee");
            } else {
                // Invalid credentials - show error page
                out.println("<html><head>");
                out.println("<title>Login Failed</title>");
                out.println("<link rel='stylesheet' type='text/css' href='css/style.css'>");
                out.println("</head><body>");
                out.println("<div id='mainpage' style='top: 0; min-height: 100vh;'>");
                out.println("<div class='login-container' style='margin-top: 100px;'>");
                out.println("<div class='error-message'>");
                out.println("<h2>Login Invalid</h2>");
                out.println("<p>The username or password you entered is incorrect.</p>");
                out.println("</div>");
                out.println("<br><a href='login.html' class='btn-primary'>Try Again</a>");
                out.println("</div></div></body></html>");
            }

        } catch (Exception ex) {
            // Handle database or other exceptions
            out.println("<html><head>");
            out.println("<title>Error</title>");
            out.println("<link rel='stylesheet' type='text/css' href='css/style.css'>");
            out.println("</head><body>");
            out.println("<div id='mainpage' style='top: 0; min-height: 100vh;'>");
            out.println("<div class='login-container' style='margin-top: 100px;'>");
            out.println("<div class='error-message'>");
            out.println("<h2>System Error</h2>");
            out.println("<p>An error occurred while processing your request.</p>");
            out.println("<p style='font-size: 12px;'>Error: " + ex.getMessage() + "</p>");
            out.println("</div>");
            out.println("<br><a href='login.html' class='btn-primary'>Go Back</a>");
            out.println("</div></div></body></html>");
            ex.printStackTrace();
        }
    }

    /**
     * Handles GET requests - redirects to login page.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("login.html");
    }
}
