🚀 Activity 1: Create a Class and Object
This activity serves as the "Hello, World!" of OOP. It establishes the basic blueprint for a Student.

Class: Student

Attributes: name, age, grade

Constructor: An initial constructor Student(String name, int age, double grade) is used to initialize the attributes.

Method: A displayInfo() method is created to print the object's details to the console.

Key Concept: This demonstrates the fundamental relationship between a class (the blueprint) and an object (the instance), as well as the use of constructors and methods.

🔒 Activity 2: Encapsulation and Getters/Setters
This activity refines the Student class from Activity 1 by introducing encapsulation.

Modification: All attributes (name, age, grade) are made private. This prevents them from being accessed or changed directly from outside the class.

Getters: Public "getter" methods (e.g., getName(), getGrade()) are added to allow outside code to read the private data.

Setters: Public "setter" methods (e.g., setAge(), setGrade()) are added to allow outside code to modify the private data.

Key Concept: This demonstrates data hiding (encapsulation). The setters also introduce the idea of validation, where the class can control how its data is changed (e.g., by ensuring grade is between 0 and 100).

🚗 Activity 3: Vehicle Class Example
This activity creates a new class, Vehicle, to demonstrate how an object's methods can change its internal state.

Class: Vehicle

Attributes (State): brand, model, speed

Methods (Behavior):

accelerate(double increment): A method that takes a value and modifies the object's internal speed attribute.

displayStatus(): A method that prints the vehicle's current state.

Key Concept: This shows the relationship between an object's state (its data) and its behavior (its methods). The accelerate method is a clear example of a behavior changing the object's state.

💰 Activity 4: Bank Account Simulation
This is the most complex activity, combining a class with user interaction.

Class: BankAccount

Attributes: accountHolder, balance

Methods: deposit(double amount), withdraw(double amount), displayBalance().

Logic: The withdraw method contains logic to check for "insufficient funds," and the deposit method checks for positive amounts.

Main Program: The main method uses a Scanner and a while loop to create an interactive menu. This allows the user to repeatedly call the deposit and withdraw methods on a BankAccount object.

Key Concept: This demonstrates creating a robust class with internal logic and interfacing it with a user via the console.

⭕ Activity 5: Circle Geometry
This activity focuses on creating a utility class that performs calculations.

Class: Circle

Attribute: radius

Methods:

getArea(): A method that returns a calculated value (Math.PI * radius * radius).

getCircumference(): A method that returns a calculated value (2 * Math.PI * radius).

displayDetails(): A helper method that calls the other two methods to print a formatted summary.

Key Concept: This demonstrates how methods can be used to perform calculations and return new values to the caller, rather than just modifying state or printing to the console. It also shows the use of the Math library.
