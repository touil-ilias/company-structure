package com.company.ui;

import com.company.domain.Department;
import com.company.factory.OrgUnitFactory;
import com.company.repository.EmployeeIterator;

public class ConsoleApp {

    public static void main(String[] args) {

        SafeRunner.run(() -> {
            Department root = OrgUnitFactory.createDepartment("Company");
            Department itDept = OrgUnitFactory.createDepartment("IT");
            Department hrDept = OrgUnitFactory.createDepartment("HR");

            itDept.add(OrgUnitFactory.createEmployee("Marco", "Developer"));
            itDept.add(OrgUnitFactory.createEmployee("Sara", "DevOps"));

            hrDept.add(OrgUnitFactory.createEmployee("Luca", "Recruiter"));

            root.add(itDept);
            root.add(hrDept);

            System.out.println("=== ORGANIGRAMMA ===");
            root.print("");

            System.out.println("\n=== TUTTI GLI IMPIEGATI (Iterator) ===");
            EmployeeIterator employeeIt = new EmployeeIterator(root);
            while (employeeIt.hasNext()) {
                var e = employeeIt.next();
                System.out.println("- " + e.getName());
            }

        }, "Errore durante l'esecuzione dell'applicazione.");
    }
}