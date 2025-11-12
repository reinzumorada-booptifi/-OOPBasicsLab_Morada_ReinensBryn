/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package OOPBasicsLab;

import java.util.Scanner;

/**
 *
 * @author MORADA_CPE112
 */
public class OOPBasicsLab {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    // --- STUDENT DEMO (ACTIVITIES 1 & 2) ---
        System.out.println("## 🚀 Activity 1 & 2: Student Demo ##");
        System.out.println("-------------------------------------");
        
        System.out.println("--- Activity 1: Creating Student Objects ---");
        // Using names Reinens Bryn Morada and Renz Dondonayos
        Student student1 = new Student("Reinens Bryn Morada", 20, 90.5);
        Student student2 = new Student("Renz Dondonayos", 21, 92.0);

        student1.displayInfo();
        student2.displayInfo();

        System.out.println("--- Activity 2: Updating and Displaying Info ---");
        // Updating grade to 2.0 as requested
        System.out.println("Updating " + student1.getName() + "'s grade to 2.0...");
        student1.setGrade(2.0); 
        System.out.println("New grade for " + student1.getName() + " is: " + student1.getGrade());
        System.out.println("\nDisplaying updated info for Student 1:");
        student1.displayInfo();

        
        // --- VEHICLE DEMO (ACTIVITY 3) ---
        System.out.println("\n\n## 🚗 Activity 3: Vehicle Demo ##");
        System.out.println("----------------------------------");

        Vehicle car = new Vehicle("Toyota", "Corolla", 60.0);
        Vehicle motorcycle = new Vehicle("Yamaha", "MT-07", 80.0);

        System.out.println("\n--- Initial Vehicle Status ---");
        car.displayStatus();
        motorcycle.displayStatus();

        System.out.println("\n--- Accelerating Vehicles ---");
        car.accelerate(25.5);
        motorcycle.accelerate(15.0);

        System.out.println("\n--- Final Vehicle Status ---");
        car.displayStatus();
        motorcycle.displayStatus();


        // --- CIRCLE GEOMETRY DEMO (ACTIVITY 5) ---
        System.out.println("\n\n## ⭕ Activity 5: Circle Geometry Demo ##");
        System.out.println("----------------------------------------");

        // 1. Create two circle objects
        Circle circle1 = new Circle(5.0);
        Circle circle2 = new Circle(12.5);

        // 2. Display their computed values
        System.out.println("--- Circle 1 Details ---");
        circle1.displayDetails();
        
        System.out.println("\n--- Circle 2 Details ---");
        circle2.displayDetails();


        // --- BANK ACCOUNT SIMULATION (ACTIVITY 4) ---
        System.out.println("\n\n## 💰 Activity 4: Bank Account Simulation ##");
        System.out.println("-------------------------------------------");
        // This helper method contains the interactive loop
        runBankSimulation();
    }

    /**
     * Helper method to run the interactive bank simulation for Activity 4.
     */
    public static void runBankSimulation() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter account holder's name to begin: ");
        String name = scanner.nextLine();
        
        // Create a new account with a $100 starting balance
        BankAccount account = new BankAccount(name, 1000.00);
        System.out.println("Welcome, " + account.getAccountHolder() + "!");
        account.displayBalance();

        int choice = 0;
        
        // Loop until the user chooses to exit (4)
        while (choice != 4) {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // Basic input validation
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                double amount;

                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: $");
                        if (scanner.hasNextDouble()) {
                            amount = scanner.nextDouble();
                            account.deposit(amount);
                        } else {
                            System.out.println("Invalid amount.");
                            scanner.next(); // Clear the invalid input
                        }
                        break;
                    case 2:
                        System.out.print("Enter withdrawal amount: $");
                        if (scanner.hasNextDouble()) {
                            amount = scanner.nextDouble();
                            account.withdraw(amount);
                        } else {
                            System.out.println("Invalid amount.");
                            scanner.next(); // Clear the invalid input
                        }
                        break;
                    case 3:
                        account.displayBalance();
                        break;
                    case 4:
                        System.out.println("Thank you for banking with us. Goodbye, " + account.getAccountHolder() + "!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select 1-4.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear the invalid input
            }
        }
        
        scanner.close(); // Close the scanner when the loop ends
    }
}