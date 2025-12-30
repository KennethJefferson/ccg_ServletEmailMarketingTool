# Email Marketing Tool - Usage Guide

## Quick Start

### 1. Database Setup

```sql
-- Connect to MySQL
mysql -u root -p

-- Create database and table
CREATE DATABASE email;
USE email;

CREATE TABLE emprecord (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(255),
    login VARCHAR(255),
    password VARCHAR(255)
);

-- Verify table creation
DESCRIBE emprecord;
```

### 2. Server Configuration

1. Start Apache Tomcat (default port 8080)
2. If port 8080 is busy, change to 8081:
   - Double-click server in Eclipse
   - Change HTTP port from 8080 to 8081
   - Save and restart

### 3. Accessing the Application

Open browser and navigate to:
```
http://localhost:8080/EmailMarketingTool/
```

## User Workflows

### Admin Workflow

1. **Login as Admin**
   - Go to Login page
   - Enter: `admin` / `admin@123`
   - Click Login → Redirects to Admin Panel

2. **Add New Employee**
   - Click "Add Employees" link
   - Fill in:
     - Employee ID (numeric)
     - Employee Name
     - Login Email
     - Password
   - Click "Add Employee"
   - Employee is added to database

3. **Send Email (as Admin)**
   - Click "Send Emails" link
   - Fill in:
     - Email To (recipient address)
     - Subject
     - Email Body
   - Click "Send Email"

### Employee Workflow

1. **Login as Employee**
   - Go to Login page
   - Enter credentials (created by Admin)
   - Click Login → Redirects to Employee Home

2. **Send Email**
   - Click "Send Emails" link
   - Compose and send email

## Email Configuration

### Gmail SMTP Setup

```java
// In EmailSenderServlet.java, update:
String sender = "your.email@gmail.com";
String password = "your-app-password";  // Not your regular password!
```

### Generating Gmail App Password

1. Go to Google Account → Security
2. Enable 2-Step Verification
3. Go to App passwords
4. Generate password for "Mail" app
5. Use this 16-character password in code

### SMTP Properties Used

```java
mail.smtp.host = smtp.gmail.com
mail.smtp.port = 465
mail.smtp.socketFactory.port = 465
mail.smtp.socketFactory.class = javax.net.ssl.SSLSocketFactory
mail.smtp.auth = true
mail.smtp.starttls.enable = true
```

## Database Operations

### View All Employees

```sql
USE email;
SELECT * FROM emprecord;
```

### Add Employee Manually

```sql
INSERT INTO emprecord VALUES (101, 'John Doe', 'john@company.com', 'password123');
```

### Delete Employee

```sql
DELETE FROM emprecord WHERE emp_id = 101;
```

## Troubleshooting

### "Class not found: com.mysql.jdbc.Driver"

- Ensure `mysql-connector-java.jar` is in `WEB-INF/lib/`
- Restart Tomcat server

### "Connection refused" to database

- Check MySQL is running: `mysql -u root -p`
- Verify port 3306 is open
- Check database credentials in servlet

### Email not sending

1. Check Gmail credentials
2. Verify "Less secure apps" or App Password
3. Check firewall isn't blocking port 465
4. Look at console for exceptions

### Session issues / "Hello null"

- HttpSession must be created before redirect
- Check `request.getSession()` is called
- Verify attribute names match

## Code Customization

### Change Admin Credentials

In `LoginCheckServlet.java`:
```java
if(user.equals("admin") && pass.equals("admin@123")) {
    // Change these values
}
```

### Change Database Connection

In servlet files:
```java
String url = "jdbc:mysql://localhost:3306/email";
String dbUser = "root";
String dbPass = "your_password";
```

### Add More Fields to Employee

1. Update SQL table:
```sql
ALTER TABLE emprecord ADD designation VARCHAR(100);
```

2. Update `register.html` with new input
3. Update `AddEmployeeServlet.java` to handle new field

## Best Practices

1. **Never commit credentials** - Use environment variables
2. **Hash passwords** - Don't store plain text passwords
3. **Validate inputs** - Prevent SQL injection
4. **Use HTTPS** - For production deployment
5. **Close connections** - Always close DB connections in finally block

## Testing Checklist

- [ ] Home page loads correctly
- [ ] Login page accessible
- [ ] Admin login works
- [ ] Employee login works
- [ ] Add employee saves to database
- [ ] Session tracking works (shows employee name)
- [ ] Email sends successfully
- [ ] Logout clears session
- [ ] Invalid login shows error

---
*For additional help, refer to README.md and CLAUDE.md*
