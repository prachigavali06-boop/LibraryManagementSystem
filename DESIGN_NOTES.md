# Design Notes – Library Management System

## 1. Architecture

The project follows a layered architecture:

- **Controller:** Handles REST API requests.
- **Service:** Contains business logic, authentication and validation.
- **Repository:** Communicates with MySQL using Spring Data JPA.
- **Model:** Represents Book, Magazine, LibraryItem and User entities.
- **DTO:** Transfers request and response data.
- **Security:** Handles JWT authentication and authorization.
- **Config:** Defines application security and password encoder configuration.
- **Exception:** Handles application errors globally.

## 2. Database Design

- MySQL is used as the relational database.
- Hibernate manages entity mapping.
- LibraryItem uses SINGLE_TABLE inheritance.
- Book and Magazine are stored in the library_item table.
- Item ID is the primary key.
- User entity stores registered usernames, BCrypt-encoded passwords and roles.
- Username is unique in the users table.

## 3. Query Design

Custom JPQL queries are used for:

- Searching items by title.
- Retrieving available library items.

Spring Data JPA repositories handle database operations for library items and users.

## 4. Error Handling

- HTTP 400 for invalid input and duplicate IDs.
- HTTP 404 when an item is not found.
- HTTP 401 for missing or invalid authentication.
- HTTP 403 when an authenticated user lacks the required permission.
- GlobalExceptionHandler handles application errors centrally.

## 5. Configuration

- Database URL, username and password are configured through environment variables instead of hardcoding credentials.
- JWT signing secret is provided through the JWT_SECRET environment variable.
- JWT expiration is configurable through application properties.
- Spring Security uses stateless session management.

## 6. Global Exception Handling and Logging

- Implemented centralized exception handling using `@RestControllerAdvice`.
- Handled `BookNotFoundException` with HTTP 404.
- Handled `IllegalArgumentException` with HTTP 400.
- Added a general `Exception` handler for unexpected errors with HTTP 500.
- Added authentication and authorization exception handling.
- Used SLF4J with Logback for application logging.
- Warning logs record expected errors and invalid requests.
- Error logs capture unexpected exceptions with stack traces.
- Sensitive internal exception details are not exposed in API responses.

## 7. Error Handling Tests

- Verified HTTP 404 for missing library items.
- Verified HTTP 400 for invalid book input.
- Verified HTTP 500 for unexpected application exceptions.
- Tested authentication service registration and login scenarios.

## 8. JWT Authentication and Spring Security

- Implemented JWT-based authentication using Spring Security.
- Users can register and log in through dedicated authentication endpoints.
- Passwords are hashed using BCryptPasswordEncoder before database storage.
- Authentication is stateless; the server does not maintain HTTP sessions.
- JWT tokens contain the authenticated username and expiration information.
- JwtAuthenticationFilter validates Bearer tokens for protected requests.
- CustomUserDetailsService loads user details and authorities from the database.

## 9. Role-Based Authorization

Two roles are supported:

- **USER:** Can view, search, issue and return library items.
- **ADMIN:** Can perform USER operations and add books and magazines.

Authorization is enforced using Spring Security and method-level security with `@PreAuthorize`.

New registrations receive the USER role by default. Users cannot select the ADMIN role during registration.

## 10. Security Components

- **SecurityConfig:** Configures endpoint access rules, stateless sessions and security filters.
- **PasswordConfig:** Provides the BCrypt password encoder.
- **JwtService:** Generates, extracts and validates JWT tokens.
- **JwtAuthenticationFilter:** Extracts and validates Bearer tokens.
- **CustomUserDetailsService:** Loads users from the database.
- **CustomAuthenticationEntryPoint:** Handles unauthorized requests with HTTP 401.
- **CustomAccessDeniedHandler:** Handles forbidden requests with HTTP 403.
- **AuthService:** Implements registration and login logic.
- **AuthController:** Exposes registration and login REST endpoints.

## 11. Security Testing

- Verified successful user registration.
- Verified successful login and JWT token generation.
- Verified invalid login credentials return HTTP 401.
- Verified duplicate usernames are rejected.
- Verified protected endpoints reject requests without a token.
- Verified USER access to ADMIN-only operations is denied with HTTP 403.
- Verified ADMIN can successfully add library books.