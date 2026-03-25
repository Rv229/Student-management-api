# Student Management API

A RESTful API built with Spring Boot for managing students and their subjects. Implements a clean layered architecture with proper exception handling and JPA-based persistence.

## Tech Stack

- **Java 17** · **Spring Boot 3.4** · **Spring Data JPA** · **Hibernate** · **MySQL** · **Maven**

## Architecture

```
Controller → Service Interface → Service Implementation → Repository → MySQL
```

Each layer has a single responsibility. Controllers handle HTTP, services contain business logic, repositories handle persistence — no layer bypasses another.

## Project Structure

```
src/main/java/com/example/NewProject1/
├── NewProject1Application.java
├── Controller/
│   ├── controller.java           # Student endpoints
│   └── SubjectController.java    # Subject endpoints
├── Service/
│   ├── StudentService.java
│   └── SubjectService.java
├── ServiceImpl/
│   ├── StudentImpl.java
│   └── Subjectimpl.java
├── StudentEntity/
│   ├── Students.java             # @OneToMany → Subject
│   └── Subject.java              # @ManyToOne → Students
├── StudentRepository/
│   ├── StudentRepo.java          # extends JpaRepository<Students, Integer>
│   └── SubjectRepo.java          # extends JpaRepository<Subject, Integer>
└── Exception/
    ├── ResourceNotFoundException.java
    ├── GlobalExpHandler.java      # @RestControllerAdvice
    └── ApiResponse.java
```

## Data Model

```
Students                     Subject
--------                     -------
rollno (PK)   ←──────────── stdId (FK)
name                         subject_id (PK, auto)
email                        subject_name
```

One student → many subjects. Cascade `ALL` — deleting a student removes their subjects.

## Getting Started

**Prerequisites:** Java 17, MySQL

```bash
# 1. Create the database
mysql -u root -p
CREATE DATABASE studentdb;

# 2. Configure credentials
# Edit src/main/resources/application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

# 3. Run
./mvnw spring-boot:run          # Mac/Linux
mvnw.cmd spring-boot:run        # Windows
```

Server starts at `http://localhost:8080`

## API Reference

### Students

| Method | Endpoint | Body | Description |
|--------|----------|------|-------------|
| `POST` | `/create` | `{"rollno":101,"name":"Vikas","email":"vikas.rajput@mail.com"}` | Create student |
| `GET` | `/read` | — | Get all students |
| `GET` | `/byId/{id}` | — | Get student by roll no |
| `PUT` | `/by/{id}` | `{"name":"...","email":"..."}` | Update student |
| `DELETE` | `/delete/{id}` | — | Delete student |

### Subjects

| Method | Endpoint | Body | Description |
|--------|----------|------|-------------|
| `POST` | `/createsubject/{studentId}` | `{"subject_name":"Maths"}` | Add subject to student |
| `GET` | `/subjects` | — | Get all subjects |
| `GET` | `/subject/{id}` | — | Get subject by ID |
| `PUT` | `/updatesubject/{id}` | `{"subject_name":"Physics"}` | Update subject |
| `DELETE` | `/deletesubject/{id}` | — | Delete subject |

## Error Handling

All exceptions are caught globally via `@RestControllerAdvice`. Invalid IDs return a structured `404` instead of a stack trace.

```json
{
  "message": "Data Not found with Id 999 in Students",
  "status": false
}
```

## Configuration

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

`ddl-auto=update` automatically creates and updates tables on startup based on entity definitions.
