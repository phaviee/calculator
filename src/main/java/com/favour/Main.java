package com.favour;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello and welcome!");
        
        while (true) {
            System.out.println("Select operation:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            
            int choice = Integer.parseInt(scanner.nextLine());
            
            if (choice == 5) {
                System.out.println("Goodbye!");
                break;
            }
            
            if (choice < 1 || choice > 4) {
                System.out.println("Invalid choice. Please try again.");
                continue;
            }
            
            System.out.println("Enter first number:");
            double num1 = Double.parseDouble(scanner.nextLine());
            System.out.println("Enter second number:");
            double num2 = Double.parseDouble(scanner.nextLine());
            
            double result;
            switch (choice) {
                case 1:
                    result = num1 + num2;
                    break;
                case 2:
                    result = num1 - num2;
                    break;
                case 3:
                    result = num1 * num2;
                    break;
                case 4:
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero.");
                        continue;
                    }
                    result = num1 / num2;
                    break;
                default:
                    result = 0;
            }
            
            System.out.println("Result: " + result);
            System.out.println(); // empty line
        }
        
        scanner.close();
    }
}
