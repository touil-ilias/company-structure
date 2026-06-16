package com.company;

import com.company.domain.Department;
import com.company.domain.Employee;
import com.company.domain.OrgUnit;
import com.company.io.FileStorage;
import com.company.repository.EmployeeIterator;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProjectTest {

    @Test
    void testAddEmployeeToDepartment() {
        Department dept = new Department("IT");
        Employee emp = new Employee("Marco", "Developer");

        dept.add(emp);

        assertEquals(1, dept.getChildren().size());
        assertSame(emp, dept.getChildren().get(0));
    }

    @Test
    void testEmployeeIteratorCountsEmployees() {
        Department root = new Department("Company");
        Department it = new Department("IT");

        it.add(new Employee("Marco", "Dev"));
        it.add(new Employee("Sara", "DevOps"));
        root.add(it);

        EmployeeIterator iterator = new EmployeeIterator(root);

        List<String> names = new ArrayList<>();
        while (iterator.hasNext()) {
            names.add(iterator.next().getName());
        }

        assertEquals(2, names.size());
        assertTrue(names.containsAll(List.of("Marco", "Sara")));
    }

    @Test
    void testFileStorageSaveAndLoad() throws Exception {
        Department root = new Department("Company");
        root.add(new Employee("Luca", "HR"));

        FileStorage storage = new FileStorage();

        Path file = Path.of("target", "test_company.txt");
        Files.createDirectories(file.getParent()); 

        storage.save(root, file);
        assertTrue(Files.exists(file), "Il file non è stato creato: " + file.toAbsolutePath());

        Department loaded = storage.load(file);

        assertNotNull(loaded);
        assertEquals("Company", loaded.getName());
        assertEquals(1, loaded.getChildren().size());

        OrgUnit child = loaded.getChildren().get(0);
        assertTrue(child instanceof Employee);

        Employee e = (Employee) child;
        assertEquals("Luca", e.getName());
        assertEquals("HR", e.getRole());
    }
}