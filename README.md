# Employee Management System

A full-stack **Employee Management System** developed using **React.js, Spring Boot, MySQL, Bootstrap, and REST APIs**. The application allows users to perform employee management operations through a responsive web interface.

## 🚀 Technologies Used

### Frontend

* React.js
* JavaScript
* HTML5
* CSS3
* Bootstrap
* Axios

### Backend

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* REST APIs
* Maven

### Database

* MySQL

### API Testing

* Postman

### Development Tools

* Visual Studio Code
* IntelliJ IDEA
* Git & GitHub

## ✨ Features

* Add new employees
* View all employees
* View employee details
* Update employee information
* Delete employees
* REST API integration
* MySQL database integration
* Responsive user interface using Bootstrap
* Frontend and backend communication using Axios

## 🏗️ Project Architecture

The application follows a full-stack architecture:

```text
React Frontend
      │
      │ REST API / Axios
      ▼
Spring Boot Backend
      │
      │ JPA / Hibernate
      ▼
MySQL Database
```

## 📁 Project Structure

```text
Employee-Management-System/
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/
│   │   ├── services/
│   │   ├── App.jsx
│   │   └── ...
│   ├── package.json
│   └── ...
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   └── ...
│
└── README.md
```

## ⚙️ Prerequisites

Make sure the following software is installed:

* Java JDK
* Node.js
* npm
* MySQL
* Maven
* Postman
* Git

## 🔧 Backend Setup

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
```

### 2. Navigate to the backend

```bash
cd backend
```

### 3. Configure MySQL

Create a MySQL database and configure the database connection in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> Replace the database username and password with your local MySQL credentials. Do not upload real passwords or sensitive credentials to GitHub.

### 4. Run the Spring Boot application

```bash
mvn spring-boot:run
```

You can also run the application directly from IntelliJ IDEA.

## 💻 Frontend Setup

Open a new terminal and navigate to the frontend:

```bash
cd frontend
```

Install the required dependencies:

```bash
npm install
```

Start the React application:

```bash
npm run dev
```

If your project uses Create React App instead of Vite:

```bash
npm start
```

## 🔌 REST API Testing

The backend REST APIs can be tested using **Postman**.

Typical operations include:

| HTTP Method | Operation          |
| ----------- | ------------------ |
| GET         | Get all employees  |
| GET         | Get employee by ID |
| POST        | Add a new employee |
| PUT         | Update an employee |
| DELETE      | Delete an employee |

Example API endpoints:

```text
GET     /api/employees
GET     /api/employees/{id}
POST    /api/employees
PUT     /api/employees/{id}
DELETE  /api/employees/{id}
```

> Update the endpoint paths above if your Spring Boot project uses different mappings.

## 🗄️ Database

The application uses **MySQL** to store employee information.

Employee records can include details such as:

* Employee ID
* First Name
* Last Name
* Email
* Department
* Other employee-related information

The database interaction is handled by **Spring Data JPA and Hibernate**.

## 🎨 User Interface

The frontend is developed using **React.js** and styled with **Bootstrap** to provide a responsive and user-friendly interface.

The React application communicates with the Spring Boot backend through REST APIs using Axios.

## 🔄 Application Flow

```text
User
 │
 ▼
React + Bootstrap UI
 │
 │ Axios
 ▼
Spring Boot REST API
 │
 │ JPA / Hibernate
 ▼
MySQL Database
```

## 📌 Future Enhancements

* User authentication and authorization
* Employee search and filtering
* Pagination
* Department management
* Employee profile management
* Improved validation and error handling
* Deployment to a cloud platform

## 👨‍💻 Author

**Mandadhi Kalyan**

B.Tech – Computer Science and Engineering

## 📄 License

This project is developed for educational and portfolio purposes.
