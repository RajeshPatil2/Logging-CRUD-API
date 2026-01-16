# Logging CRUD API – Spring Boot Project

## 📌 Project Overview
This project is a **Spring Boot REST API** that performs **CRUD operations** (Create, Read, Update, Delete) on User data and demonstrates **logging using SLF4J & Logback**.

It is a simple backend project designed to show **real-time API development**, **database integration**, and **logging practices** used in industry-level applications.

---

## 🛠 Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- RESTful Web Services
- MySQL Database
- SLF4J Logger
- Maven
- Git & GitHub

## 📂 Project Features
- Create User (POST)
- Get All Users (GET)
- Get User By ID (GET)
- Update User (PUT)
- Delete User (DELETE)
- Logging for API actions
- Database integration with MySQL

---

## 🔗 API Endpoints
| HTTP Method | Endpoint | Description |
|------------|----------|------------|
| POST | `/users` | Create new user |
| GET | `/users` | Fetch all users |
| GET | `/users/{id}` | Fetch user by ID |
| PUT | `/users/{id}` | Update user |
| DELETE | `/users/{id}` | Delete user |

---

## ❓ Interview / HR Questions & Answers

### Q1. What is this project about?
**Answer:**  
This project is a Spring Boot CRUD REST API where user data is stored in a MySQL database, and logging is implemented to track API operations like create, fetch, update, and delete.

---

### Q2. What CRUD operations did you implement?
**Answer:**  
I implemented:
- Create user using POST API  
- Read all users and single user using GET API  
- Update user using PUT API  
- Delete user using DELETE API  

---

### Q3. How did you implement REST APIs?
**Answer:**  
I used `@RestController` with mappings like `@PostMapping`, `@GetMapping`, `@PutMapping`, and `@DeleteMapping` to expose REST endpoints.

---

### Q4. How is logging used in this project?
**Answer:**  
I used **SLF4J Logger** to log important actions such as:
- Creating a new user  
- Fetching user details  
- Updating user data  
- Deleting user data  

This helps in debugging and monitoring application behavior.

---

### Q5. Which database did you use and how?
**Answer:**  
I used **MySQL** database and configured it using `application.properties`.  
Spring Data JPA is used to interact with the database.

---

### Q6. What annotations did you use in this project?
**Answer:**  
Some important annotations:
- `@RestController`
- `@Service`
- `@Entity`
- `@Autowired`
- `@Id`
- `@GeneratedValue`

---

### Q7. What is the role of Service layer?
**Answer:**  
The service layer contains business logic and interacts with the repository layer to perform database operations.

---

### Q8. How did you handle database operations?
**Answer:**  
I used **Spring Data JPA Repository** which provides built-in methods like `save()`, `findAll()`, `findById()`, and `deleteById()`.

---

### Q9. Why logging is important in real projects?
**Answer:**  
Logging helps developers:
- Track application flow  
- Debug issues  
- Monitor API usage  
- Identify errors in production  

---

### Q10. What did you learn from this project?
**Answer:**  
- Building REST APIs using Spring Boot  
- CRUD operations using JPA  
- Logging best practices  
- Database connectivity  
- Clean project structure  

---

## ▶ How to Run the Project
1. Clone the repository
2. Configure MySQL database
3. Update `application.properties`
4. Run the application using Spring Boot
5. Test APIs using Postman

---

## 👨‍💻 Developer
**Rajesh Patil**  
Java & Spring Boot Developer  
