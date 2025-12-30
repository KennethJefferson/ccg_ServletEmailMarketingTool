# Email Marketing Tool

A Java Servlet-based web application for email marketing that allows employees to send promotional emails to clients about technology trends.

## 📋 Project Overview

This project implements an email marketing tool where:
- **Admin** can add employees and send emails
- **Employees** can login and send promotional emails
- **MySQL database** stores employee credentials
- **Java Mail API** handles email delivery via SMTP

## 🛠️ Tech Stack

- **Backend**: Java Servlets (Servlet API 4.0)
- **Database**: MySQL with JDBC connectivity
- **Email**: Java Mail API with SMTP (Gmail)
- **Frontend**: HTML5, CSS3
- **Server**: Apache Tomcat 8.5+

## 📁 Project Structure

```
Project_ServletEmailMarketingTool/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/emailmarketing/servlets/
│       │       ├── LoginCheckServlet.java      # Handles login authentication
│       │       ├── AddEmployeeServlet.java     # Adds new employees
│       │       ├── EmployeeHomeServlet.java    # Employee dashboard
│       │       └── EmailSenderServlet.java     # Sends emails via SMTP
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── web.xml                     # Deployment descriptor
│           │   └── lib/                        # JAR dependencies
│           ├── css/
│           │   └── style.css                   # Application styling
│           ├── index.html                      # Home page
│           ├── login.html                      # Login page
│           ├── register.html                   # Employee registration
│           ├── admin.html                      # Admin dashboard
│           └── email.html                      # Email composition page
├── sql/
│   └── database_setup.sql                      # Database schema
├── README.md
├── USAGE.md
├── CHANGELOG.md
└── CLAUDE.md
```

## 📋 Prerequisites

1. **JDK 1.8+** installed
2. **Apache Tomcat 8.5+** configured
3. **MySQL Server 5.7+** running
4. **Eclipse IDE** (or any Java IDE with servlet support)

## 🗄️ Database Setup

1. Open MySQL command line:
```sql
CREATE DATABASE email;
USE email;

CREATE TABLE emprecord (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(255),
    login VARCHAR(255),
    password VARCHAR(255)
);
```

## 📦 Required JAR Files

Place these in `WEB-INF/lib/`:
1. `mysql-connector-java-8.0.x.jar` - MySQL JDBC driver
2. `javax.mail.jar` - Java Mail API
3. `activation.jar` - JavaBeans Activation Framework

## 🚀 Deployment Steps

1. **Import Project** into Eclipse as Dynamic Web Project
2. **Add JAR files** to `WEB-INF/lib/` folder
3. **Configure Tomcat** server in Eclipse
4. **Run database script** to create schema
5. **Update credentials** in servlet files:
   - Database username/password in `AddEmployeeServlet.java` and `LoginCheckServlet.java`
   - Gmail credentials in `EmailSenderServlet.java`
6. **Deploy to Tomcat** and access at `http://localhost:8080/EmailMarketingTool/`

## 🔐 Default Credentials

### Admin Login
- **Username**: admin
- **Password**: admin@123

### Sample Employee
- Create via Admin panel → Add Employee

## ⚠️ Gmail SMTP Configuration

For Gmail SMTP to work, you need to:
1. Enable "Less secure app access" OR
2. Create an App Password (recommended for 2FA accounts)
3. Update the sender email and password in `EmailSenderServlet.java`

## 📝 Features

- ✅ Admin and Employee role-based login
- ✅ Session management using HttpSession
- ✅ Employee registration (Admin only)
- ✅ Email composition with To, Subject, Body
- ✅ SMTP email delivery via Gmail
- ✅ Responsive frontend design
- ✅ MySQL database integration

## 🎓 Learning Outcomes

From this project, you will learn:
- Creating web applications with Servlet technology
- JDBC database connectivity in web applications
- Session tracking with HttpSession
- Java Mail API for sending emails
- Frontend integration with servlets

## 📜 License

Educational project for learning Java Servlets.

---
*Generated from Java Servlets Course - Email Marketing Tool Case Study*
