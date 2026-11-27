# Online Quiz Application

## Project Overview
The Online Quiz Application is a web-based application developed using Java, Spring Boot, and MySQL. It allows students to participate in online quizzes and view their results after completing the quiz.

The application provides functionality to manage students, questions, quizzes, and quiz results through a structured backend architecture.

## Features

- **Student Management:** Manage student details.
- **Question Management:** Add and manage quiz questions.
- **Quiz Management:** Create and manage quizzes.
- **Quiz Link Sharing:** Generate and share quiz links with students.
- **Result Processing:** Calculate and display student quiz results.
- **REST APIs:** Handle application operations through RESTful APIs.

## Technologies Used

- Java
- Spring Boot
- MySQL
- JDBC / SQL
- REST APIs
- Maven
- Postman

## Project Architecture

The application follows a layered architecture to maintain separation of concerns.

```text
Controller Layer
       |
Service Layer
       |
DAO / Repository Layer
       |
MySQL Database
```

### Layer Responsibilities

- **Controller:** Handles incoming HTTP requests and API responses.
- **Service:** Contains application business logic.
- **DAO / Repository:** Handles database operations and SQL queries.
- **Database:** Stores student, quiz, question, and result information.

## Database Modules

- Student
- Question
- Quiz
- Quiz Link
- Student Result



## Project Objective

The main objective of this project is to simplify the online quiz process by allowing students to participate in quizzes through shared links and track their performance through automatically processed results.

## Author

**Vishal Kumar**

Java Backend Developer
