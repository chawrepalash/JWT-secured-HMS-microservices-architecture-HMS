package com.hospital.hospital_management_system;

import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*")
public class PatientController {

    // =========================================
    // ADMIT PATIENT API
    // =========================================

    @PostMapping("/admit")
    public String admitPatient(@RequestBody PatientRequest request) {

        try {

            String json = """
                {
                    "name":"%s",
                    "age":22,
                    "disease":"%s"
                }
                """.formatted(
                    request.getName(),
                    request.getDisease()
            );

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:9090/patients"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpClient client = HttpClient.newHttpClient();

            HttpResponse<String> response =
                    client.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            System.out.println(response.body());

            return "Patient Saved Through Microservice Successfully";

        } catch (Exception e) {

            e.printStackTrace();

            return "Backend Error: " + e.getMessage();
        }
    }
}

// =========================================
// REQUEST MODEL
// =========================================

class PatientRequest {

    private int id;
    private String name;
    private String mobile;
    private String disease;
    private String ward;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }
}