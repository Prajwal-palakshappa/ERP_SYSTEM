package com.erp.controller;

import com.erp.dao.EmployeeDAO;
import com.erp.model.Employee;
import java.sql.SQLException;
import java.util.List;

public class EmployeeController {
    private EmployeeDAO employeeDAO;
    
    public EmployeeController() {
        this.employeeDAO = new EmployeeDAO();
    }
    
    public void addEmployee(String name, String email, String department, double salary) {
        try {
            Employee employee = new Employee(name, email, department, salary);
            employeeDAO.createEmployee(employee);
            System.out.println("Employee added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding employee: " + e.getMessage());
        }
    }
    
    public void viewAllEmployees() {
        try {
            List<Employee> employees = employeeDAO.getAllEmployees();
            if (employees.isEmpty()) {
                System.out.println("No employees found.");
            } else {
                System.out.println("\n=== EMPLOYEES ===");
                for (Employee emp : employees) {
                    System.out.println(emp);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving employees: " + e.getMessage());
        }
    }
    
    public void updateEmployee(int id, String name, String email, String department, double salary) {
        try {
            Employee employee = new Employee(name, email, department, salary);
            employee.setId(id);
            employeeDAO.updateEmployee(employee);
            System.out.println("Employee updated successfully!");
        } catch (SQLException e) {
            System.out.println("Error updating employee: " + e.getMessage());
        }
    }
    
    public void deleteEmployee(int id) {
        try {
            employeeDAO.deleteEmployee(id);
            System.out.println("Employee deleted successfully!");
        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
        }
    }
}