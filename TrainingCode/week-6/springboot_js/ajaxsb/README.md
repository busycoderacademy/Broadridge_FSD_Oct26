# AJAX Email Check — Spring Boot + JSP

A small teaching/demo application using **Spring Boot 3.2.12**, **Java 21**, **Maven**, JSP, Spring Data JPA, and an in-memory H2 database.

## Requirements
- JDK 21
- Maven 3.8.6+ (or use the Maven wrapper if you add one)
- IntelliJ IDEA or another Java IDE

## Run
From this project directory:

```bash
mvn spring-boot:run
```

Open http://localhost:8080/

The project is packaged as a WAR because JSP is not supported in a Spring Boot executable JAR. The Spring Boot Maven plugin can run this WAR project in development.

## Try the AJAX check
- Existing sample email: `aarav.sharma@example.com`
- Another existing sample: `priya.verma@example.com`
- Available example: `new.user@example.com`

Enter an email and move focus to another field. The browser calls:

```http
GET /api/check-email?email=aarav.sharma%40example.com
```

The response is JSON, for example:

```json
{"email":"aarav.sharma@example.com","available":false,"message":"This email is already registered."}
```

The JSP JavaScript updates only the message beside the email input. The user can continue filling the form without a full-page reload.

## H2 console
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:ajaxdemo`
- User: `sa`
- Password: leave blank

## Important
The AJAX availability check is for user experience only. The form submission checks the email again, and the database has a unique constraint on email to protect against concurrent duplicate registrations. In a production app, also validate input, use CSRF protection, and avoid exposing unnecessary account-existence information.
