package com.emailmarketing.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * AddEmployeeServlet - Handles employee registration/addition to the database.
 *
 * This servlet:
 * - Receives employee data from registration form
 * - Inserts new employee record into MySQL database
 * - Shows success/error message and redirects to admin panel
 *
 * URL Mapping: /AddEmployee
 * Method: POST
 *
 * @author Email Marketing Tool
 * @version 1.0
 */
@WebServlet("/AddEmployee")
public class AddEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Database configuration - UPDATE THESE VALUES
    private static final String DB_URL = "jdbc:mysql://localhost:3306/email";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";  // Change to your MySQL password

    /**
     * Handles POST requests for adding new employees.
     *
     * @param request  The HttpServletRequest containing employee form data
     * @param response The HttpServletResponse for sending result page
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish database connection
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            // Get form parameters
            int empId = Integer.parseInt(request.getParameter("e1"));  // Employee ID
            String empName = request.getParameter("e2");                // Employee Name
            String empLogin = request.getParameter("e3");               // Login Email
            String empPassword = request.getParameter("e4");            // Password

            // Prepare INSERT statement using PreparedStatement (prevents SQL injection)
            String sql = "INSERT INTO emprecord (emp_id, emp_name, login, password) VALUES (?, ?, ?, ?)";
            PreparedStatement pstm = con.prepareStatement(sql);

            // Set parameter values
            pstm.setInt(1, empId);
            pstm.setString(2, empName);
            pstm.setString(3, empLogin);
            pstm.setString(4, empPassword);

            // Execute the INSERT statement
            int rowsAffected = pstm.executeUpdate();

            // Close database resources
            pstm.close();
            con.close();

            if (rowsAffected > 0) {
                // Success - Show success message
                out.println("<html><head>");
                out.println("<title>Employee Added</title>");
                out.println("<link rel='stylesheet' type='text/css' href='css/style.css'>");
                out.println("<meta http-equiv='refresh' content='3;url=admin.html'>");
                out.println("</head><body>");
                out.println("<div id='mainpage' style='top: 0; min-height: 100vh;'>");
                out.println("<div class='form-container' style='margin-top: 100px; text-align: center;'>");
                out.println("<div class='success-message'>");
                out.println("<h2>Employee Added Successfully!</h2>");
                out.println("<p>Employee ID: " + empId + "</p>");
                out.println("<p>Employee Name: " + empName + "</p>");
                out.println("<p>Login Email: " + empLogin + "</p>");
                out.println("</div>");
                out.println("<br><p>Redirecting to Admin Panel in 3 seconds...</p>");
                out.println("<a href='admin.html' class='btn-primary'>Go to Admin Panel</a>");
                out.println("</div></div></body></html>");
            } else {
                // No rows affected - something went wrong
                out.println("<html><head>");
                out.println("<title>Error</title>");
                out.println("<link rel='stylesheet' type='text/css' href='css/style.css'>");
                out.println("</head><body>");
                out.println("<div id='mainpage' style='top: 0; min-height: 100vh;'>");
                out.println("<div class='form-container' style='margin-top: 100px; text-align: center;'>");
                out.println("<div class='error-message'>");
                out.println("<h2>Failed to Add Employee</h2>");
                out.println("<p>No records were inserted. Please try again.</p>");
                out.println("</div>");
                out.println("<br><a href='register.html' class='btn-primary'>Try Again</a>");
                out.println("</div></div></body></html>");
            }

        } catch (NumberFormatException e) {
            // Invalid Employee ID format
            out.println("<html><head>");
            out.println("<title>Error</title>");
            out.println("<link rel='stylesheet' type='text/css' href='css/style.css'>");
            out.println("</head><body>");
            out.println("<div id='mainpage' style='top: 0; min-height: 100vh;'>");
            out.println("<div class='form-container' style='margin-top: 100px; text-align: center;'>");
            out.println("<div class='error-message'>");
            out.println("<h2>Invalid Employee ID</h2>");
            out.println("<p>Employee ID must be a valid number.</p>");
            out.println("</div>");
            out.println("<br><a href='register.html' class='btn-primary'>Try Again</a>");
            out.println("</div></div></body></html>");

        } catch (Exception ex) {
            // Handle database or other exceptions
            out.println("<html><head>");
            out.println("<title>Error</title>");
            out.println("<link rel='stylesheet' type='text/css' href='css/style.css'>");
            out.println("</head><body>");
            out.println("<div id='mainpage' style='top: 0; min-height: 100vh;'>");
            out.println("<div class='form-container' style='margin-top: 100px; text-align: center;'>");
            out.println("<div class='error-message'>");
            out.println("<h2>System Error</h2>");
            out.println("<p>An error occurred while adding the employee.</p>");
            out.println("<p style='font-size: 12px;'>Error: " + ex.getMessage() + "</p>");
            out.println("</div>");
            out.println("<br><a href='register.html' class='btn-primary'>Try Again</a>");
            out.println("</div></div></body></html>");
            ex.printStackTrace();
        }
    }

    /**
     * Handles GET requests - redirects to registration page.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("register.html");
    }
}
