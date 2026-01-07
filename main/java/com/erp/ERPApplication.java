package com.erp;

import com.erp.view.ConsoleView;

public class ERPApplication {
    public static void main(String[] args) {
        System.out.println("Starting ERP System...");
        ConsoleView view = new ConsoleView();
        view.displayMainMenu();
    }
}