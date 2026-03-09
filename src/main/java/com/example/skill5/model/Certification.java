package com.example.skill5.model;


import org.springframework.stereotype.Component;

@Component
public class Certification {
    private int id = 101;
    private String name = "Java Spring Core";
    private String dateOfCompletion = "2026-03-01";

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDateOfCompletion() { return dateOfCompletion; }

    @Override
    public String toString() {
        return "Certification [id=" + id + ", name=" + name + ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}
