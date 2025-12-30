# Claude Code Instructions - Email Marketing Tool

## Project Context

This is a Java Servlet-based email marketing application that demonstrates:
- Servlet technology for web application development
- JDBC database connectivity
- Java Mail API for SMTP email sending
- Session management with HttpSession

## Project Structure

```
src/main/java/com/emailmarketing/servlets/
├── LoginCheckServlet.java     # Authentication logic
├── AddEmployeeServlet.java    # Employee CRUD operations
├── EmployeeHomeServlet.java   # Employee dashboard with session
└── EmailSenderServlet.java    # Email composition and sending

src/main/webapp/
├── WEB-INF/
│   ├── web.xml                # Servlet mappings
│   └── lib/                   # JAR dependencies
├── css/style.css              # Application styling
├── index.html                 # Landing page
├── login.html                 # Login form
├── register.html              # Employee registration
├── admin.html                 # Admin panel
└── email.html                 # Email composition
```

## Key Technical Decisions

### Servlet Annotations vs web.xml
- Using `@WebServlet` annotations for cleaner code
- URL mappings: `/LoginCheck`, `/AddEmployee`, `/Employee`, `/EmailSender`

### Session Management
- Using HttpSession for tracking logged-in users
- Session attribute: `username` stores employee name
- Session created after successful login in LoginCheckServlet

### Database Connection
- JDBC with MySQL Connector
- Connection URL: `jdbc:mysql://localhost:3306/email`
- Table: `emprecord` with columns (emp_id, emp_name, login, password)

### Email Configuration
- Gmail SMTP: smtp.gmail.com:465
- SSL/TLS enabled
- Requires App Password (not regular Gmail password)

## Common Modifications

### Adding New Fields to Employee

1. Modify SQL:
```sql
ALTER TABLE emprecord ADD column_name VARCHAR(255);
```

2. Update register.html with new input field
3. Add parameter handling in AddEmployeeServlet.java
4. Update PreparedStatement with new column

### Changing Admin Credentials

In LoginCheckServlet.java, modify:
```java
if(user.equals("newadmin") && pass.equals("newpassword")) {
    response.sendRedirect("admin.html");
}
```

### Adding New Servlet

1. Create new Java class extending HttpServlet
2. Add `@WebServlet("/YourServletPath")` annotation
3. Override `doGet` or `doPost` methods
4. Add form action in HTML to point to servlet

## Debugging Tips

### Database Issues
- Check MySQL is running on port 3306
- Verify mysql-connector-java.jar is in WEB-INF/lib
- Check credentials in servlet connection strings

### Email Issues
- Gmail requires App Password for SMTP
- Check for MessagingException in console
- Verify sender email and password are correct

### Session Issues
- Ensure request.getSession() is called
- Verify attribute names match between set and get
- Check redirect happens after session attribute is set

## Build Commands

### Compile with Eclipse
- Right-click project → Build Project
- Export as WAR for deployment

### Deploy to Tomcat
1. Copy WAR to Tomcat/webapps/
2. Or use Eclipse "Run on Server"

## Dependencies

Place in WEB-INF/lib/:
- mysql-connector-java-8.0.x.jar
- javax.mail.jar
- activation.jar

## Testing Workflow

1. Start MySQL and create database
2. Start Tomcat server
3. Access http://localhost:8080/EmailMarketingTool/
4. Test admin login: admin / admin@123
5. Add an employee
6. Test employee login
7. Test email sending

## Security Notes (for production)

- Hash passwords before storing (use BCrypt)
- Use PreparedStatement to prevent SQL injection (already implemented)
- Store credentials in environment variables
- Enable HTTPS for production
- Implement CSRF protection
- Add input validation on server side
