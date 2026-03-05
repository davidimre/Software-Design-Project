# 🎾 AceMatch: Tennis Tournament Management System

### 🚀 Overview
AceMatch is a distributed platform designed to streamline the organization and management of tennis tournaments. The system handles the entire lifecycle of a competition, from player registration and bracket generation to real-time score tracking and historical performance analytics.



### 🏗️ Core Functionalities
The application provides tailored experiences for different user roles, secured by an enterprise-grade backend:
* **Tournament Organization:** Automates the creation of match schedules and provides tools for officials to record scores.
* **Player Management:** Comprehensive registration system using `UserDto` for secure data handling.
* **Real-time Updates:** Integrated `EmailService` to notify players of upcoming matches, time changes, or results.
* **Performance Tracking:** Maintains a central database of player statistics, allowing for the calculation of rankings based on tournament outcomes.

### 🛠️ Technical Deep Dive
* **Secure Authentication Layer:** Uses **Spring Security** with a custom `UserDetailsService` to protect player and admin data.
* **Role-Based Access Control (RBAC):** Distinct permissions ensure that only authorized officials can modify match results, while players have read-only access to brackets.
* **Layered Architecture:** Built on a decoupled Spring Boot structure—separating Controllers (API), Services (Logic), and Repositories (Database)—to ensure the system can scale for large-scale national tournaments.

### 🛠️ Tech Stack
* **Framework:** Spring Boot 3.x, Spring Security
* **Data Access:** Spring Data JPA with Hibernate
* **Security:** BCrypt password encoding and session management
* **Communication:** Automated SMTP integration via `EmailService`
* **Database:** PostgreSQL / MySQL

### ⚙️ How to Run
1. **Database Setup:** Run the provided SQL initialization scripts to create the tournament, player, and match tables.
2. **Environment Config:** Update `application.properties` with your database and mail server credentials.
3. **Build & Launch:**
   ```bash
   mvn clean install
   mvn spring-boot:run