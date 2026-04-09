package com.mycompany.vehiclemaxxing;

public class Jeep extends Vehicle implements LandVehicle{
    private int numWheels;
    
    public Jeep(String name, int maxPassengers, int maxSpeed, int numWheels){
        super(name, maxPassengers, maxSpeed);
        this.numWheels = numWheels;
    }
    
    public int getNumWheels(){
        return this.numWheels;
    }
    
    public void setNumWheels(int numWheels){
        this.numWheels = numWheels;
    }
    
    public void soundHorn(){
        System.out.println("Honk!");
    }
    
    @Override
    public void drive(){
        System.out.println("Jeep Starting Noises");
    }
}
