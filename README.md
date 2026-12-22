# QuizMaster – Programming Quiz Application

QuizMaster is a web-based programming quiz application developed using Java, Spring Boot, Spring Security, Thymeleaf and H2 Database.

It helps students improve their programming knowledge through multiple-choice quizzes, timed challenges and performance tracking.

## Features

### 1. User Authentication

- User registration
- Secure login and logout
- Password encryption using BCrypt
- Individual user dashboards

### 2. Programming Categories

The application provides four programming categories:

- Java
- Python
- C
- C++

### 3. Quiz System

- 20 rounds for each programming language
- 100 questions per language
- 400 questions in total
- 5 questions per round
- Multiple-choice questions
- Different difficulty levels
- Question explanations

### 4. Timer System

- 7-minute timer for each quiz
- Live countdown
- Warning when one minute remains
- Automatic submission when time expires

### 5. Round Unlocking System

- Complete rounds sequentially
- Score at least 4 out of 5 to pass
- Unlock the next round after passing
- Track progress separately for each programming language

### 6. Dashboard

- Registered student name
- Total quiz attempts
- Average score
- Highest score
- Recent quiz attempts

### 7. Quiz History

- View completed quizzes
- View scores and percentages
- Track previous attempts

### 8. User Interface

- Modern CSS design
- Responsive layout
- Attractive backgrounds
- Animated visual elements

## Technologies Used

| Technology      | Purpose                        |
| --------------- | ------------------------------ |
| Java 21         | Programming language           |
| Spring Boot     | Backend framework              |
| Spring MVC      | Web application architecture   |
| Spring Security | Authentication and security    |
| Spring Data JPA | Database operations            |
| Thymeleaf       | Frontend template engine       |
| HTML5           | Page structure                 |
| CSS3            | Styling and design             |
| JavaScript      | Timer and interactive features |
| H2 Database     | Database                       |
| Maven           | Build management               |

## Requirements

Before running the project, install:

- JDK 21
- Visual Studio Code or another Java IDE
- Git

## How to Run the Project

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project

Open the cloned project folder in Visual Studio Code.

### Step 3: Run the Application

Open the terminal in the project root directory.

On Windows, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

### Step 4: Open the Application

Open your browser and visit:

```text
http://localhost:8080
```

Register a new account and start using QuizMaster.

## Database Configuration

QuizMaster uses the H2 database.

The database is configured in:

```text
src/main/resources/application.properties
```

The default local database configuration uses:

```properties
spring.datasource.url=jdbc:h2:file:./data/quizmasterdb
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

The local database directory is excluded from GitHub.

## Project Structure

```text
quizmaster/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/quizmaster/
│       │       ├── entity/
│       │       ├── model/
│       │       ├── repository/
│       │       ├── service/
│       │       ├── HomeController.java
│       │       ├── AuthController.java
│       │       ├── SecurityConfig.java
│       │       └── QuizmasterApplication.java
│       │
│       └── resources/
│           ├── static/
│           │   └── css/
│           │       └── style.css
│           │
│           ├── templates/
│           └── application.properties
│
├── .gitignore
├── README.md
├── pom.xml
├── mvnw
└── mvnw.cmd
```

## Future Improvements

- Add more programming questions.
- Add administrator functionality.
- Introduce leaderboards.
- Add detailed performance analytics.
- Improve the user interface.

## Author

QuizMaster – Programming Quiz Application

Developed as a programming learning and assessment project.
