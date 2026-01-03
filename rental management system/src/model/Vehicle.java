package model;

public class Vehicle{
    private int vehicleId;
    private String brand;
    private String model;
    private double pricePerDay;
    private boolean available;

    public Vehicle() {}

    public Vehicle(String brand, String model, double pricePerDay, boolean available){
        //this.vehicleId= vehicleId;
        this.brand= brand;
        this.model= model;
        this.pricePerDay= pricePerDay;
        this.available= available;

    }

    public Vehicle(int vehicleId, String brand, String model, double pricePerDay, boolean available){
        this.vehicleId= vehicleId;
        this.brand= brand;
        this.model= model;
        this.pricePerDay= pricePerDay;
        this.available= available;

    }

    public int getVehicleId(){ return vehicleId; }
    public void setVehicleId(int vehicleId){ this.vehicleId= vehicleId; }

    public String getBrand(){ return brand; }
    public void setBrand(String brand){ this.brand= brand; }

    public String getModel(){ return model; }
    public void setModel(String model){ this.model= model; }

    public double getPricePerDay(){ return pricePerDay; }
    public void setPricePerDay(double pricePerDay){ this.pricePerDay= pricePerDay; }

    public boolean getAvailable(){ return available; }
    public void setAvailable(boolean available){ this.available= available; }

    @Override
    public String toString(){
        return vehicleId+ " - "+ brand+" "+ model+" | "+pricePerDay;
    }
}