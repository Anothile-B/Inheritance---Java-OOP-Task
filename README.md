Project Description
This project demonstrates the concept of inheritance in Java through a simple Vehicle and Car example. 

It covers:
-Creating a superclass (Vehicle) with attributes and methods.
-Creating a subclass (Car) that inherits from the Vehicle class.
-Demonstrating method usage and polymorphism with a drive and honk action.
-The project shows how child classes can inherit properties and behaviors from parent classes and extend functionality with their own methods.


Classes Overview
1️. Vehicle (Superclass)
The Vehicle class represents a general vehicle with the following attributes:
brand (String) – the brand of the vehicle
speed (int) – the current speed of the vehicle

Methods:
-getBrand() / setBrand(String) – Getter and setter for brand
-getSpeed() / setSpeed(int) – Getter and setter for speed
-drive() – Displays a message showing the vehicle brand and speed

-public void drive() {
    System.out.println("The car brand: " + brand +
                     " is driving at a speed of " + speed + " km/h");
}



2️. Car (Subclass)

The Car class inherits from Vehicle and adds its own behavior.

Methods:
-honk() – Prints a message demonstrating the car honking while showing the brand and speed
-public void honk() {
    System.out.println("The car branded: " + getBrand() + " is honking at the car in front of it while driving at " +
            getSpeed() + " km/h.");
}


Inheritance Explanation:
-The Car class automatically has access to the brand and speed attributes from Vehicle via getters and setters.
-It extends functionality by adding its own method (honk()) without modifying the parent class.


3️. Inheritance1 (Main Class)

The Inheritance1 class demonstrates the usage of the Vehicle and Car classes:

-Creates a Car object
-Sets brand and speed
-Calls the drive() method from Vehicle
-Calls the honk() method from Car

Car myCar = new Car();
myCar.setBrand("Toyota");
myCar.setSpeed(50);
myCar.drive();
myCar.honk();


Output Example:

The car brand: Toyota is driving at a speed of 50 km/h
The car branded: Toyota is honking at the car in front of it while driving at 50 km/h.


Usage
-Clone or download the repository.
-Open in an IDE like NetBeans 
-Compile and run the Inheritance1 class.
-Observe how the Car object inherits attributes from Vehicle and uses both drive() and honk() methods.


Key Concepts Demonstrated
-Java Inheritance
-Encapsulation (private variables with getters and setters)
-Subclass extending superclass functionality
-Method overriding (if needed in future enhancements)

