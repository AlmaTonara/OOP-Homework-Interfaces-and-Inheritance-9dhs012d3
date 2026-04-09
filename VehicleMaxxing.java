package com.mycompany.vehiclemaxxing;

public class VehicleMaxxing {

    public static void main(String[] args) {
        Jeep beep = new Jeep("Beepers", 4, 60, 4);
        Frigate fridge = new Frigate("Fridge", 200, 33, 5000);
        Hovercraft homercraft = new Hovercraft("Homercraft", 8, 40, 0, 0);
        
        beep.drive();
        beep.soundHorn();
        fridge.launch();
        fridge.fireGun();
        homercraft.drive();
        homercraft.launch();
        homercraft.enterLand();
        homercraft.enterSea();
    }
}
