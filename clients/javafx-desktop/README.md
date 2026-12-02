# HMS JavaFX Desktop Client

Desktop GUI client built with JavaFX (`src/Main.java` and `src/style.css`).

## How It Connects to the Backend

1. **Authentication**: Calls `POST http://localhost:8081/auth/login` (`auth-service`) to obtain a JWT token.
2. **Patient Operations**: Sends `Bearer <token>` requests through the API Gateway (`http://localhost:9090/patients`) to fetch and admit patients via `patient-service`.

## Running Locally

1. Ensure `eureka-server`, `auth-service`, `patient-service`, and `api-gateway` are running.
2. Open `clients/javafx-desktop` in IntelliJ IDEA (JDK 21 + JavaFX SDK configured).
3. Run `Main.java` with JavaFX VM options:
   ```text
   --module-path <PATH_TO_JAVAFX_LIB> --add-modules javafx.controls,javafx.fxml
   ```
