package com.company.factory;

import com.company.domain.Department;
import com.company.domain.Employee;

public class OrgUnitFactory {

    private OrgUnitFactory() {
    }

    public static Department createDepartment(String name) {
        return new Department(name);
    }

    public static Employee createEmployee(String name, String role) {
        return new Employee(name, role);
    }
}