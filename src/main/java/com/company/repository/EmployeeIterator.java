package com.company.repository;

import com.company.domain.Department;
import com.company.domain.Employee;
import com.company.domain.OrgUnit;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Stack;

public class EmployeeIterator implements Iterator<Employee> {

    private final Stack<OrgUnit> stack = new Stack<>();
    private Employee nextEmployee;

    public EmployeeIterator(Department root) {
        if (root == null) {
            throw new IllegalArgumentException("Root department cannot be null");
        }
        stack.push(root);
        findNext();
    }

    private void findNext() {
        nextEmployee = null;

        while (!stack.isEmpty()) {
            OrgUnit current = stack.pop();

            if (current instanceof Employee emp) {
                nextEmployee = emp;
                return;
            }

            if (current instanceof Department dept) {
                List<OrgUnit> children = dept.getChildren();
                for (int i = children.size() - 1; i >= 0; i--) {
                    stack.push(children.get(i));
                }
            }
        }
    }

    @Override
    public boolean hasNext() {
        return nextEmployee != null;
    }

    @Override
    public Employee next() {
        if (nextEmployee == null) {
            throw new NoSuchElementException("No more employees");
        }
        Employee result = nextEmployee;
        findNext();
        return result;
    }
}