package com.example.studentcrud.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentRequest {

    @NotBlank(message = "Naam blank nahi hona chahiye")
    @Size(min = 2, message = "Naam kam se kam 2 characters ka hona chahiye")
    private String name;
    @Email(message = "Valid email address hona chahiye")
    @NotBlank(message = "Email blank nahi honi chahiye")
    private String email;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


}
