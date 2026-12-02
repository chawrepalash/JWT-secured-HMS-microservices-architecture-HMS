import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main extends Application {

    // =========================================
    // BACKEND URL
    // =========================================

    private static final String BASE_URL =
            "http://localhost:8085";

    TextArea outputArea = new TextArea();

    @Override
    public void start(Stage stage) {

        // =========================
        // SIDEBAR
        // =========================

        Label logo = new Label("HOSPITAL");

        Button dashboardBtn = new Button("Dashboard");
        Button patientBtn = new Button("Patients");
        Button wardBtn = new Button("Wards");
        Button inventoryBtn = new Button("Inventory");
        Button financeBtn = new Button("Finance");

        dashboardBtn.setMaxWidth(Double.MAX_VALUE);
        patientBtn.setMaxWidth(Double.MAX_VALUE);
        wardBtn.setMaxWidth(Double.MAX_VALUE);
        inventoryBtn.setMaxWidth(Double.MAX_VALUE);
        financeBtn.setMaxWidth(Double.MAX_VALUE);

        VBox sidebar = new VBox(15);

        sidebar.getChildren().addAll(
                logo,
                dashboardBtn,
                patientBtn,
                wardBtn,
                inventoryBtn,
                financeBtn
        );

        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(220);

        sidebar.getStyleClass().add("sidebar");

        dashboardBtn.getStyleClass().add("sidebar-button");
        patientBtn.getStyleClass().add("sidebar-button");
        wardBtn.getStyleClass().add("sidebar-button");
        inventoryBtn.getStyleClass().add("sidebar-button");
        financeBtn.getStyleClass().add("sidebar-button");

        logo.getStyleClass().add("logo");

        // =========================
        // TOP BAR
        // =========================

        Label title = new Label("Hospital Management Dashboard");

        title.getStyleClass().add("title");

        HBox topBar = new HBox(title);

        topBar.setPadding(new Insets(20));

        topBar.getStyleClass().add("top-bar");

        // =========================
        // PATIENT FORM
        // =========================

        Label patientTitle = new Label("Admit Patient");

        patientTitle.getStyleClass().add("section-title");

        TextField idField = new TextField();
        idField.setPromptText("Patient ID");

        TextField nameField = new TextField();
        nameField.setPromptText("Patient Name");

        TextField mobileField = new TextField();
        mobileField.setPromptText("Mobile Number");

        TextField diseaseField = new TextField();
        diseaseField.setPromptText("Disease");

        ComboBox<String> wardBox = new ComboBox<>();

        wardBox.getItems().addAll(
                "General Ward",
                "ICU",
                "Emergency"
        );

        wardBox.setPromptText("Select Ward");

        Button admitBtn = new Button("Admit Patient");

        admitBtn.getStyleClass().add("admit-button");

        // =========================
        // OUTPUT AREA
        // =========================

        outputArea.setPrefHeight(250);

        // ==================================================
        // FETCH PATIENT DATA
        // ==================================================

        patientBtn.setOnAction(event -> {

            try {

                // =========================================
                // LOGIN FIRST TO GET JWT TOKEN
                // =========================================

                String loginJson = """
                        {
                            "username":"admin",
                            "password":"admin123"
                        }
                        """;

                HttpClient client = HttpClient.newHttpClient();

                HttpRequest loginRequest = HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:8081/auth/login"))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(loginJson))
                        .build();

                HttpResponse<String> loginResponse =
                        client.send(loginRequest, HttpResponse.BodyHandlers.ofString());

                String token = loginResponse.body();

                // =========================================
                // FETCH PATIENTS
                // =========================================

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:9090/patients"))
                        .header("Authorization", "Bearer " + token)
                        .GET()
                        .build();

                HttpResponse<String> response =
                        client.send(request, HttpResponse.BodyHandlers.ofString());

                outputArea.clear();

                outputArea.appendText(
                        "===== JWT Secured Patients =====\n\n"
                );

                outputArea.appendText(response.body() + "\n");

            } catch (Exception ex) {

                ex.printStackTrace();

                outputArea.setText(
                        "JWT Fetch Failed:\n"
                                + ex.getMessage()
                );
            }
        });

        // ==================================================
        // ADMIT PATIENT
        // ==================================================

        admitBtn.setOnAction(e -> {

            try {

                // =========================================
                // LOGIN AND GET JWT TOKEN
                // =========================================

                String loginJson = """
                        {
                            "username":"admin",
                            "password":"admin123"
                        }
                        """;

                HttpClient client = HttpClient.newHttpClient();

                HttpRequest loginRequest = HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:8081/auth/login"))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(loginJson))
                        .build();

                HttpResponse<String> loginResponse =
                        client.send(loginRequest, HttpResponse.BodyHandlers.ofString());

                String token = loginResponse.body();

                // =========================================
                // FORM DATA
                // =========================================

                int id = Integer.parseInt(idField.getText());

                String name = nameField.getText();

                String mobile = mobileField.getText();

                String disease = diseaseField.getText();

                String ward = wardBox.getValue();

                if (ward == null) {
                    throw new IllegalArgumentException(
                            "Please select a ward option."
                    );
                }

                // =========================================
                // JSON PAYLOAD
                // =========================================

                String jsonPayload = String.format(
                        "{\"name\":\"%s\", \"age\":22, \"disease\":\"%s\"}",
                        name,
                        disease
                );

                // =========================================
                // SEND SECURED REQUEST
                // =========================================

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:9090/patients"))
                        .header("Content-Type", "application/json")
                        .header("Authorization", "Bearer " + token)
                        .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                        .build();

                HttpResponse<String> response =
                        client.send(request, HttpResponse.BodyHandlers.ofString());

                // =========================================
                // OUTPUT
                // =========================================

                outputArea.appendText(
                        "=================================\n"
                                + "JWT Secured Patient Admission\n"
                                + "=================================\n"
                                + "Server Message: " + response.body() + "\n"
                                + "JWT Authentication Successful\n"
                                + "ID Reference : " + id + "\n"
                                + "Name Profile : " + name + "\n"
                                + "Ward Unit    : " + ward + "\n\n"
                );

                // =========================================
                // CLEAR FIELDS
                // =========================================

                idField.clear();
                nameField.clear();
                mobileField.clear();
                diseaseField.clear();
                wardBox.setValue(null);

            } catch (Exception ex) {

                ex.printStackTrace();

                Alert alert = new Alert(Alert.AlertType.ERROR);

                alert.setTitle("JWT Authentication Error");

                alert.setHeaderText(
                        "Failed to Authenticate Request"
                );

                alert.setContentText(
                        "JWT validation failed.\n\n"
                                + "Details: "
                                + ex.getMessage()
                );

                alert.showAndWait();
            }
        });

        // =========================
        // CENTER CONTENT
        // =========================

        VBox centerContent = new VBox(15);

        centerContent.getChildren().addAll(
                patientTitle,
                idField,
                nameField,
                mobileField,
                diseaseField,
                wardBox,
                admitBtn,
                outputArea
        );

        centerContent.setPadding(new Insets(20));

        // =========================
        // MAIN LAYOUT
        // =========================

        BorderPane root = new BorderPane();

        root.setLeft(sidebar);
        root.setTop(topBar);
        root.setCenter(centerContent);

        // =========================
        // SCENE
        // =========================

        Scene scene = new Scene(root, 1000, 650);

        scene.getStylesheets().add(
                getClass().getResource("style.css").toExternalForm()
        );

        stage.setTitle("Hospital Management System");

        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}