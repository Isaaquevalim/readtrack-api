# 📚 ReadTrack API (Backend)

> A robust Spring Boot REST API for tracking reading habits, managing personal libraries, and generating AI-driven insights to improve reading consistency.

## 🎯 The Project
ReadTrack is a backend application designed to solve a real-world problem: maintaining consistency in reading habits. More than just a CRUD for books, this system logs daily reading progress and is designed to integrate with AI (Google Gemini) to analyze user performance, provide intelligent summaries, and deliver motivational feedback based on reading streaks.

## 🚀 Tech Stack
This project is built with enterprise-level standards and layered architecture:
* **Java 17+**: Core programming language.
* **Spring Boot**: Framework for the REST API and dependency injection.
* **Spring Data JPA & Hibernate**: Object-Relational Mapping (ORM).
* **PostgreSQL**: Relational database for robust data persistence.
* **Lombok**: Boilerplate code reduction.
* **Maven**: Dependency management.

## 🏗️ Architecture & Patterns
The application strictly follows the **Layered Architecture** pattern to ensure separation of concerns, scalability, and clean code:
* `Controller Layer`: Handles HTTP requests and responses.
* `Service Layer`: Contains business logic and future AI integrations.
* `Repository Layer`: Manages database transactions.
* **DTO Pattern (Data Transfer Object)**: Used to encapsulate data and prevent exposing database entities directly to the client, preventing Mass Assignment vulnerabilities.

## 🚧 Upcoming Features (Roadmap)
- [x] Database modeling and Entity creation.
- [ ] CRUD operations for Books and Reading Logs.
- [ ] Implement AI-Powered Insights: Send user reading frequency to Gemini API to return personalized motivational feedback and progress analysis.
- [ ] AI-Generated Book Summaries and quizzes.
- [ ] Frontend Integration (React.js / Chart.js) for modern data visualization.

## 👨‍💻 Author
**Isaque Rodrigues Valim**
* Aspiring Junior Backend Developer
* Focus on Java, Spring Boot, and AI Integration.