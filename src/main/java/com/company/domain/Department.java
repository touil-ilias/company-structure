package com.company.domain;

import java.util.ArrayList;
import java.util.List;

public class Department implements OrgUnit {

    private final String name;
    private final List<OrgUnit> children = new ArrayList<>();

    public Department(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Department name cannot be null or blank");
        }
        this.name = name;
    }

    public void add(OrgUnit unit) {
        children.add(unit);
    }

    public List<OrgUnit> getChildren() {
        return List.copyOf(children);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "+ Department: " + name);
        for (OrgUnit child : children) {
            child.print(indent + "  ");
        }
    }
}