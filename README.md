# Student Management Microservices

A Spring Boot microservices project demonstrating **API Gateway**, **Eureka Service Discovery**, and **Feign Client communication** for managing students and courses.

---

## 📘 Architecture Overview
- **Eureka Server** → Service registry (`http://localhost:8761`)
- **API Gateway** → Entry point for all APIs (`http://localhost:9090`)
- **Student Service** → Manages student data (`http://localhost:8081`)
- **Course Service** → Manages course data (`http://localhost:8082`)

Services register with Eureka, and API Gateway routes requests to them using service names.

---

## ⚙️ Technologies Used
- Java 17
- Spring Boot 3.x
- Spring Cloud (Gateway, Eureka, OpenFeign)
- Hibernate / JPA
- MySQL Database

---

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com/mr-kamlesh-pawar/Student-Management-Microservices.git
cd Student-Management-Microservices
```

### 2. Start Eureka Server
```bash
mvn spring-boot:run -pl eureka-server
```
Access dashboard: `http://localhost:8761`

### 3. Start Course Service
Configure `application.properties` with your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/coursedb
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```
Run:
```bash
mvn spring-boot:run -pl course-service
```

### 4. Start Student Service
Configure `application.properties` with your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```
Run:
```bash
mvn spring-boot:run -pl student-service
```

### 5. Start API Gateway
```bash
mvn spring-boot:run -pl api-gateway
```

---

## 📡 API Endpoints

### Student Service (via Gateway)
- **Save Student**
  ```http
  POST http://localhost:9090/students/save
  ```

- **Get Student by ID**
  ```http
  GET http://localhost:9090/students/get/{id}
  ```

### Course Service (via Gateway)
- **Save Course**
  ```http
  POST http://localhost:9090/courses/save
  ```
- **Get Course by ID**
  ```http
  GET http://localhost:9090/courses/{id}
  ```

---

## 👨‍💻 Author
**Kamlesh Pawar**  
GitHub: https://github.com/mr-kamlesh-pawar
