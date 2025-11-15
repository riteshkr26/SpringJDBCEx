package com.example.SpringJDBCEx;

public class NotesJdbc {

/*
=======================================================
        SPRING JDBC + SPRING BOOT INTERVIEW NOTES
=======================================================

1) What is Spring JDBC?
------------------------
- Spring JDBC simplifies database operations (insert, update, query).
- Uses JdbcTemplate for CRUD instead of writing boilerplate JDBC code.

Q: Why JdbcTemplate?
A: It handles resource management (connection, statement, result set)
   and reduces boilerplate.

-------------------------------------------------------

2) Important Annotations
-------------------------
@Component   → Marks a class as Spring bean
@Scope       → Defines bean scope (singleton, prototype, etc.)
@Repository  → Data access layer, interacts with DB
@Service     → Business logic layer
@Autowired   → Dependency Injection
@SpringBootApplication → Entry point of Spring Boot app

-------------------------------------------------------

3) Layered Architecture
------------------------
Model (Entity)  → Represents table (e.g., Student)
Repository      → Handles SQL queries using JdbcTemplate
Service         → Contains business logic
Main App        → Runs the project, connects layers

-------------------------------------------------------

4) Key Concepts
---------------
- JdbcTemplate: Main class to interact with DB.
- RowMapper: Maps ResultSet rows into Java objects.
- Dependency Injection: Spring auto-injects JdbcTemplate/beans using @Autowired.
- Datasource: Configured in application.properties for DB connection.
- Exception Handling: @Repository translates SQL exceptions into Spring’s DataAccessException.

-------------------------------------------------------

5) Common Interview Questions
------------------------------
Q: What is JdbcTemplate?
A: A helper class that simplifies database access and handles resources automatically.

Q: Why use RowMapper in Spring JDBC?
A: To convert each row from ResultSet into a Java object.

Q: How does Spring Boot configure JdbcTemplate?
A: Spring Boot auto-configures JdbcTemplate if spring-boot-starter-jdbc is on classpath and datasource is defined.

Q: What is the role of @Repository in JDBC?
A: Marks the class as DAO, provides exception translation.

Q: Difference between Statement, PreparedStatement, and JdbcTemplate?
A:
- Statement → plain SQL, risk of SQL injection
- PreparedStatement → precompiled SQL, safer, faster
- JdbcTemplate → wraps PreparedStatement, manages resources, reduces boilerplate

Q: Why use @Scope("prototype") on model beans?
A: Ensures a new object is created every time it is requested, useful for entities like Student.

Q: How does Dependency Injection work in Spring JDBC?
A: @Autowired injects JdbcTemplate into Repository and Repository into Service.

Q: How does Spring Boot reduce JDBC boilerplate?
A: Auto-configures DataSource & JdbcTemplate, no need for manual DriverManager or connection handling.

=======================================================
END OF NOTES
=======================================================
*/


}

