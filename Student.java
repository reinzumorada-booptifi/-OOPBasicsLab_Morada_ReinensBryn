/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OOPBasicsLab;

/**
 *
 * @author MORADA_CPE112
 */
public class Student {
// Attributes are private
    private String name;
    private int age;
    private double grade;

    // Constructor
    public Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    // displayInfo method
    public void displayInfo() {
        System.out.println("Student Details:");
        System.out.println("  Name: " + getName());
        System.out.println("  Age: " + getAge());
        System.out.println("  Grade: " + getGrade());
        System.out.println();
    }

    // --- Getters ---
    public String getName() { return this.name; }
    public int getAge() { return this.age; }
    public double getGrade() { return this.grade; }

    // --- Setters ---
    public void setName(String name) { this.name = name; }
    
    public void setAge(int age) {
        if (age > 0) { // Simple validation
            this.age = age; 
        }
    }
    
    public void setGrade(double grade) {
        if (grade >= 0.0 && grade <= 100.0) { // Simple validation
            this.grade = grade;
        } else {
            System.out.println("Invalid grade (" + grade + "). Grade was not changed.");
        }
    }
}

// -------------------------------------------------------------------

/**
 * Activity 3: Vehicle Class
 */
class Vehicle {
    // Attributes (private for good practice)
    private String brand;
    private String model;
    private double speed; 

    // Constructor
    public Vehicle(String brand, String model, double speed) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }

    // accelerate method
    public void accelerate(double increment) {
        if (increment > 0) {
            this.speed += increment;
            System.out.println(this.brand + " " + this.model + " accelerated by " + increment + " km/h.");
        } else {
            System.out.println("Cannot accelerate by a negative or zero amount.");
        }
    }

    // displayStatus method
    public void displayStatus() {
        System.out.println("  -> Vehicle: " + brand + " " + model + ", Current Speed: " + speed + " km/h");
    }
}

// -------------------------------------------------------------------

/**
 * Activity 4: BankAccount Class
 */
class BankAccount {
    // Attributes (private for encapsulation)
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = (initialBalance > 0) ? initialBalance : 0.0;
    }
    
    // Getter for account holder (used in main demo)
    public String getAccountHolder() {
        return this.accountHolder;
    }

    // deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited $" + String.format("%.2f", amount));
            displayBalance();
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds. Cannot withdraw $" + String.format("%.2f", amount));
            System.out.println("Your available balance is $" + String.format("%.2f", balance));
        } else {
            balance -= amount;
            // Corrected "String.F.format" typo from earlier
            System.out.println("Successfully withdrew $" + String.format("%.2f", amount));
            displayBalance();
        }
    }

    // displayBalance method
    public void displayBalance() {
        System.out.printf("Current Balance: $%.2f\n", balance);
    }
}

// -------------------------------------------------------------------

/**
 * Activity 5: Circle Class
 */
class Circle {
    // Attribute (private for encapsulation)
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = (radius > 0) ? radius : 0.0;
    }

    // getArea method
    public double getArea() {
        return Math.PI * radius * radius;
    }

    // getCircumference method
    public double getCircumference() {
        return 2 * Math.PI * radius;
    }

    // displayDetails method
    public void displayDetails() {
        System.out.println("Circle with Radius: " + radius);
        System.out.printf("  - Calculated Area: %.2f\n", getArea());
        System.out.printf("  - Calculated Circumference: %.2f\n", getCircumference());
    }
}