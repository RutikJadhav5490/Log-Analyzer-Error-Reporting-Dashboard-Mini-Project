# Log Analyzer & Error Reporting Dashboard

## Overview

The Log Analyzer & Error Reporting Dashboard is a Java-based web application designed to help Production Support and Application Support teams analyze application error logs efficiently.

The system processes large log files (500+ records), stores structured error data in PostgreSQL, and provides a JSP-based dashboard for filtering, searching, and exporting error reports.

---

## Features

### Log File Processing
- Read and parse application log files.
- Process 500+ error records.
- Extract:
  - Timestamp
  - Application Name
  - Error Type
  - SQL Query
  - Error Message
  - Priority Level (P1-P4)

### Database Storage
- Store parsed logs in PostgreSQL.
- Support fast searching and filtering.

### Dashboard Filters
Users can filter logs using:

- Timestamp
- Application Name
- Error Type
- Query Text
- Priority Level (P1, P2, P3, P4)

### Search Results
- Display matching errors in a tabular format.
- View detailed error information.

### CSV Export
- Download filtered error records.
- Generate CSV reports for incident investigation and RCA.

### Reporting & Analytics
- Total Error Count
- Priority-wise Error Distribution
- Application-wise Failure Count
- Critical (P1) Incident Tracking

---

## Technology Stack

| Layer | Technology |
|---------|------------|
| Frontend | JSP, HTML, CSS, Bootstrap |
| Backend | Java Servlet |
| Database | PostgreSQL |
| Build Tool | Maven |
| Server | Apache Tomcat |
| Connectivity | JDBC |
| Export Utility | OpenCSV |
| Version Control | Git & GitHub |

---

## System Architecture

```text
Error Log File
      |
      v
Log Parser Utility
      |
      v
PostgreSQL Database
      |
      v
JDBC Layer
      |
      v
Java Servlets
      |
      v
JSP Dashboard
      |
      +---- Search & Filters
      |
      +---- CSV Download
```

---

## Project Structure

```text
LogAnalyzerProject
|
├── src/main/java
│
├── controller
│   ├── DashboardServlet.java
│   └── ExportCSVServlet.java
│
├── dao
│   └── LogDAO.java
│
├── model
│   └── ErrorLog.java
│
├── parser
│   └── LogFileReader.java
│
├── util
│   └── DBConnection.java
│
├── src/main/webapp
│   ├── dashboard.jsp
│   ├── results.jsp
│   └── css
│
├── logs
│   └── application.log
│
├── pom.xml
│
└── README.md
```

---

## Database Schema

### error_logs

```sql
CREATE TABLE error_logs(
    id SERIAL PRIMARY KEY,
    timestamp TIMESTAMP,
    application_name VARCHAR(100),
    priority VARCHAR(10),
    error_type VARCHAR(100),
    query_text TEXT,
    error_message TEXT
);
```

---

## Sample Log Format

```text
2026-12-08 10:15:33|BillingApp|P1|Database Error|SELECT * FROM customer|Connection Timeout

2026-12-08 10:30:44|OrderApp|P2|NullPointerException|INSERT INTO Orders|Object Null

2026-12-08 11:10:21|PaymentApp|P1|SQL Error|UPDATE Payment|Deadlock Found
```

---

## Dashboard Workflow

### Step 1
Upload or process application log files.

### Step 2
Store parsed records into PostgreSQL.

### Step 3
Apply filters:
- Timestamp
- Application Name
- Error Type
- Query Text
- Priority

### Step 4
Display matching errors.

### Step 5
Download filtered records as CSV.

---

## Future Enhancements

- Real-time log monitoring
- Email notifications for P1 incidents
- Dashboard charts and graphs
- Spring Boot migration
- REST APIs
- Elasticsearch integration
- Kibana visualization
- Role-based access control

---

## Production Support Use Case

This project simulates a real-world Production Support environment where support engineers analyze application logs, identify critical issues, track incidents, perform root cause analysis (RCA), and generate reports for stakeholders.

---

## Learning Outcomes

Through this project, users will gain hands-on experience with:

- Java
- JSP
- Servlets
- JDBC
- PostgreSQL
- SQL
- Maven
- Tomcat
- Log Analysis
- CSV Report Generation
- Production Support Concepts

---

## Author

**Rutik Jadhav**

Associate Software Engineer

GitHub: https://github.com/RutikJadhav5490

---

## License

This project is created for educational and learning purposes.
