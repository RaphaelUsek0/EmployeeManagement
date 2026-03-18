package com.example.management;

public class Employee {
    private String id;
    private String name;
    private String department;
    private String salary;
    private String email;
    private String fullTime;
    private String role;

    public Employee(String id, String name, String department, String salary,
                    String email, String fullTime, String role) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.email = email;
        this.fullTime = fullTime;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getSalary() {
        return salary;
    }

    public String getEmail() {
        return email;
    }

    public String getFullTime() {
        return fullTime;
    }

    public String getRole() {
        return role;
    }
}