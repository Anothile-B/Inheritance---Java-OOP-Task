/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance.pkg1;

/**
 *
 * @author 27817
 */
public class Vehicle {
    // Create Data fields (another word for data fields are variables)
    private String brand; // (TO CREATE THE GETTER AND SETTERS SELECT YOUR VARIABLES GO TO SOURCE AT THE TOP THE SELECT INSERT CODE AND SELLECT ALL THEN GENERATE)
    private int speed;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
    // Create a Drive method in the vehicle class
    public void drive() {
        System.out.println("The car brand: " + brand +
                         " is driving at a speed of " + speed + " km/h");
    }
}
