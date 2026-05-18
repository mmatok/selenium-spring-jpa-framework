# Enterprise Test Automation Framework

A scalable, backend-driven web automation framework built with Java, Spring Boot, Selenium WebDriver, and Spring Data JPA.

## 🏗 Architecture
This project moves beyond standard hardcoded Selenium scripts by implementing a professional layered architecture:
* **UI Testing Layer:** Selenium WebDriver and TestNG handle browser interactions and assertions.
* **Service Layer:** Encapsulates business logic and acts as a middleman between the tests and the database.
* **Data Access Layer:** Spring Data JPA and Hibernate map Java Entities (`User`, `TenantCase`) directly to a MySQL database, eliminating raw JDBC queries and hardcoded credentials.

## 🚀 Technologies Used
* Java 17+
* Spring Boot & Spring Data JPA
* Selenium WebDriver
* TestNG
* MySQL
* Maven

## 🗄️ Database Setup
To run this project locally, you will need a local MySQL server running.
1. Create a database named `saucedemo`.
2. Execute the `database/schema.sql` script to build the architecture and seed the test data.
3. Update the `src/main/resources/application.yml` file with your local MySQL username and password.

## 🧪 Running the Tests
Tests can be executed via your IDE or by running the following Maven command:
`mvn clean test`