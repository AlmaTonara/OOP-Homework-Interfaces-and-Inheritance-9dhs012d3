package com.mycompany.vehiclemaxxing;

public class Frigate extends Vehicle implements SeaVessel{
    private int displacement;
    
    public Frigate(String name, int maxPassengers, int maxSpeed, int displacement){
        super(name, maxPassengers, maxSpeed);
        this.displacement = displacement;
    }
    
    public int getDisplacement(){
        return this.displacement;
    }
    
    public void setDisplacement(int displacement){
        this.displacement = displacement;
    }
    
    public void fireGun(){
        System.out.println("Brrrrr");
    }
    
    @Override
    public void launch(){
        System.out.println("Frigate Launching Noises");
    }
}

