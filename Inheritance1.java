/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inheritance.pkg1;

/**
 *
 * @author 27817
 */
public class Inheritance1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*
        CREATE A CLASS NAMED VEHICLE THAT CONTAINS DATA FIELDS FOR THE BRAND AND SPEED. INCLUDE GET AND SET 
        METHODS FOR THESE FIELDS. NEXT, CREATE A SUBCLASS NAMED CAR. CREATE A DRIVE METHOD IN THE VEHICLE CLASS AND CRAFT
        A HONK METHOD IN THE CAR CLASS. DEMONSTRATE THE USAGE OF THE METHODS DRIVE AND HONK
        */
        
        // Create an instance of the car class
        Car myCar = new Car();
                
                myCar.setBrand("Toyota");
                myCar.setSpeed(50);
                
                // Display the messages --> drive() and honk()
                myCar.drive();
                myCar.honk();
    }
    
}
