package com.company.domain;

public class Employee implements OrgUnit {

    private final String name;
    private final String role;

    public Employee(String name, String role) {
        // Input sanitization: evita stato inconsistente
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name cannot be null or blank");
        }
        if (role == null || role.isBlank()) {
            throw new IllegalArgumentException("Employee role cannot be null or blank");
        }
        this.name = name.strip();
        this.role = role.strip();
    }

    public String getRole() {
        return role;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "- Employee: " + name + " (" + role + ")");
    }
}
