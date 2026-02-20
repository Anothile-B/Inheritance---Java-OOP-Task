/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance.pkg1;

/**
 *
 * @author 27817
 */
public class Car extends Vehicle {
    /*
    CAR --> Child class/sub class will inherit all attritubtes and properties from the parent class/super class
    /base class
    */
    
    // Create a Honk() method
    public void honk() {
        System.out.println("The car branded: " + getBrand() + " is honking at the car in front of it while driving at " +
                getSpeed() + " km/h.");
             
    }
    
}
