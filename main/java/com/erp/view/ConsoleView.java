package com.erp.view;

import com.erp.controller.EmployeeController;
import com.erp.controller.ProductController;
import java.util.Scanner;

public class ConsoleView {
    private Scanner scanner;
    private EmployeeController employeeController;
    private ProductController productController;
    
    public ConsoleView() {
        this.scanner = new Scanner(System.in);
        this.employeeController = new EmployeeController();
        this.productController = new ProductController();
    }
    
    public void displayMainMenu() {
        while (true) {
            System.out.println("\n=== ERP SYSTEM ===");
            System.out.println("1. Employee Management");
            System.out.println("2. Product Management");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    employeeMenu();
                    break;
                case 2:
                    productMenu();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
    
    private void employeeMenu() {
        while (true) {
            System.out.println("\n=== EMPLOYEE MANAGEMENT ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    employeeController.viewAllEmployees();
                    break;
                case 3:
                    updateEmployee();
                    break;
                case 4:
                    deleteEmployee();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
    
    private void productMenu() {
        while (true) {
            System.out.println("\n=== PRODUCT MANAGEMENT ===");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    productController.viewAllProducts();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
    
    private void addEmployee() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        System.out.print("Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();
        
        employeeController.addEmployee(name, email, department, salary);
    }
    
    private void updateEmployee() {
        System.out.print("Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        System.out.print("Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();
        
        employeeController.updateEmployee(id, name, email, department, salary);
    }
    
    private void deleteEmployee() {
        System.out.print("Employee ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        employeeController.deleteEmployee(id);
    }
    
    private void addProduct() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Price: ");
        double price = scanner.nextDouble();
        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();
        
        productController.addProduct(name, category, price, quantity);
    }
    
    private void updateProduct() {
        System.out.print("Product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Price: ");
        double price = scanner.nextDouble();
        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();
        
        productController.updateProduct(id, name, category, price, quantity);
    }
    
    private void deleteProduct() {
        System.out.print("Product ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        productController.deleteProduct(id);
    }
}