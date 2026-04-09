package com.mycompany.vehiclemaxxing;

public class Hovercraft extends Vehicle implements LandVehicle, SeaVessel{
    private int numWheels;
    private int displacement;
    
    public Hovercraft(String name, int maxPassengers, int maxSpeed, int numWheels, int displacement){
        super(name, maxPassengers, maxSpeed);
        this.numWheels = numWheels;
        this.displacement = displacement;
    }
    
    public int getNumWheels(){
        return this.numWheels;
    }
    
    public void setNumWheels(int numWheels){
        this.numWheels = numWheels;
    }
    
    public int getDisplacement(){
        return this.displacement;
    }
    
    public void setDisplacement(int displacement){
        this.displacement = displacement;
    }
    
    public void enterLand(){
        System.out.println("Entering land");
    }
    
    public void enterSea(){
        System.out.println("Entering sea");
    }
    
    @Override
    public void drive(){
        System.out.println("Hovercraft Starting Noises");
    }
    
    @Override
    public void launch(){
        System.out.println("Hovercraft Launching Noises");
    }
}
