package com.example.student_service.model;

public class Student {
    @SuppressWarnings("unused")
    private String id;
    @SuppressWarnings("unused")
    private String name;
    @SuppressWarnings("unused")
    private String program;
    @SuppressWarnings("unused")
    private double gpa;

    public Student() {}

    public Student(String id, String name, String program, double gpa) {
        this.id = id;
        this.name = name;
        this.program = program;
        this.gpa = gpa;
    }

    public String getId() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getId'");
    }

    // getters + setters
}
