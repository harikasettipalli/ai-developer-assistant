# AI Developer Assistant

An AI-powered developer interview preparation platform built using Java, Spring Boot, MySQL, HTML, CSS, and JavaScript.

AI Developer Assistant helps students prepare for technical interviews through interview questions, practice quizzes, bookmarks, performance tracking, and an interactive developer assistant.

## Features

### 1. User Authentication
- User registration and login.
- Role-based access control.
- Separate Admin and Student roles.
- Profile management.
- Secure password handling.

### 2. Interview Questions
- Browse technical interview questions.
- Search and filter questions.
- Admin can add, edit, and delete interview questions.
- Students can view and bookmark questions.
- Personalized bookmarks for each student.

### 3. AI Assistant
- Interactive developer question assistant.
- Get explanations for programming topics.
- Helps with technical interview preparation.

### 4. Practice Quiz
- Topic-based quizzes.
- Different difficulty levels.
- Timed quiz sessions.
- Automatic score calculation.
- Answer review and explanations.
- Quiz history and performance tracking.

### 5. Dashboard
- Personalized dashboard.
- Track interview preparation progress.
- View quiz performance.
- Dashboard statistics.
- Performance analytics and charts.

### 6. Admin User Management
- View registered users.
- View total Admin and Student counts.
- Manage user roles.
- Admin-only user management access.

## Technologies Used

### Backend
- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven

### Frontend
- HTML5
- CSS3
- JavaScript
- Thymeleaf

### Database
- MySQL 8.0

### Development Tools
- Spring Tool Suite (STS)
- Eclipse IDE
- MySQL Workbench
- Git
- GitHub

## Project Structure

```text
ai-developer-assistant/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/harika/developerassistant/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── quiz/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── user/
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   └── js/
│   │       ├── templates/
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── pom.xml
└── README.md
```

## Installation and Setup

### Prerequisites

- Java JDK 17
- MySQL 8.0
- Maven
- Spring Tool Suite or Eclipse IDE

### 1. Clone the Repository

```bash
git clone https://github.com/harikasettipalli/ai-developer-assistant.git
```

### 2. Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE developer_assistant;
```

### 3. Configure Database Credentials

Set the following environment variables on your system:

```text
DB_URL=jdbc:mysql://localhost:3306/developer_assistant
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
```

Do not upload actual database passwords or credentials to GitHub.

### 4. Import the Project

- Open Spring Tool Suite.
- Select File → Import.
- Choose Existing Maven Projects.
- Select the cloned project folder.
- Click Finish.
- Wait for Maven dependencies to download.

### 5. Run the Application

Open:

`AiDeveloperAssistantApplication.java`

Right-click and select:

Run As → Spring Boot App

### 6. Access the Application

Open your browser and visit:

```text
http://localhost:9099
```

## User Roles

| Role | Permissions |
|---|---|
| Admin | Manage interview questions and user roles |
| Student | View questions, bookmark questions, and take quizzes |

## Future Enhancements

- Integration with Large Language Models (LLMs).
- Retrieval-Augmented Generation (RAG).
- Expanded programming interview question bank.
- Advanced learning analytics.
- Personalized interview preparation recommendations.

## Developer

**Harika Royal**

B.Tech – Computer Science and Artificial Intelligence

GitHub: [Harika Royal](https://github.com/harikasettipalli)

## Repository

[AI Developer Assistant – GitHub](https://github.com/harikasettipalli/ai-developer-assistant)

---

If you find this project useful, feel free to explore the repository.