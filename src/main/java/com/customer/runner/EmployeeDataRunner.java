package com.customer.runner;

import com.customer.entity.Department;
import com.customer.entity.Employee;
import com.customer.repository.DepartmentRepository;
import com.customer.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class EmployeeDataRunner implements CommandLineRunner {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("STARTING MANY-TO-ONE DATA PERSISTENCE RUNNER");
        System.out.println("=================================================");

        // 1. Create one Department
        Department dept = new Department("IT Department");
        departmentRepository.save(dept);
        System.out.println("Saved Department: " + dept.getDeptName() + " (ID: " + dept.getId() + ")");

        // 2. Create many Employees for that Department
        Employee emp1 = new Employee("Alice", dept);
        Employee emp2 = new Employee("Bob", dept);
        Employee emp3 = new Employee("Charlie", dept);

        // 3. Save Employees
        employeeRepository.saveAll(Arrays.asList(emp1, emp2, emp3));

        System.out.println("SUCCESS: Saved 3 Employees to " + dept.getDeptName());
        System.out.println("=================================================");
    }
}
