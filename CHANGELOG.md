# Changelog

All notable changes to the Email Marketing Tool project.

## [1.0.0] - 2024-01-01

### Added
- Initial release of Email Marketing Tool
- Home page with navigation (index.html)
- Login page with form validation (login.html)
- Admin dashboard with dual functionality (admin.html)
- Employee home with session-based greeting (EmployeeHomeServlet.java)
- Employee registration page (register.html)
- Email composition page (email.html)
- LoginCheckServlet for authentication
- AddEmployeeServlet for employee management
- EmailSenderServlet with Gmail SMTP integration
- CSS styling with responsive design
- MySQL database integration
- Session tracking with HttpSession
- Database schema (database_setup.sql)

### Features
- Role-based access (Admin vs Employee)
- Admin can add employees to database
- Admin and employees can send marketing emails
- Session-based user identification
- SMTP email delivery via Gmail
- Clean, modern UI with CSS styling

### Technical Details
- Java Servlets API 4.0
- JDBC with MySQL Connector
- Java Mail API with SSL/TLS
- Apache Tomcat 8.5+ compatible

---

## Future Enhancements (Planned)

### [1.1.0] - Planned
- Password hashing (BCrypt)
- Email templates
- Bulk email sending
- Email history/logs
- Employee list view

### [1.2.0] - Planned
- Email attachments support
- CC/BCC fields
- Email scheduling
- Dashboard analytics

### [2.0.0] - Planned
- JSP integration for dynamic content
- Spring MVC migration
- REST API endpoints
- Database connection pooling
