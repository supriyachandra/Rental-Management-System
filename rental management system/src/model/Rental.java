package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {
    private int rentalId;
    private int customerId;
    private int vehicleId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalCost;

    public Rental() {}

    public Rental(int rentalId, int customerId, int vehicleId,
                  LocalDate startDate, LocalDate endDate, double totalCost) {
                        this.rentalId = rentalId;
                        this.customerId = customerId;
                        this.vehicleId = vehicleId;
                        setStartDate(startDate);
                        setEndDate(endDate);
                        this.totalCost = totalCost;
    }


    public long getRentalDays(){
        if(startDate== null || endDate== null|| endDate.isBefore(startDate)){
            return 0;
        }
        return ChronoUnit.DAYS.between(startDate, endDate) +1;
    }


    public double CalculateCost(double dailyCost){
        return getRentalDays()* dailyCost;
    }

    private void validateDates(LocalDate start, LocalDate end){
        if (start != null && end != null && end.isBefore(start)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
    }


    public int getRentalId() { return rentalId; }
    public void setRentalId(int rentalId) { this.rentalId = rentalId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getVehicleId() { return vehicleId; }
    public void setVehicleId(int vehicleId) { this.vehicleId = vehicleId; }

    public double getTotalCost() { return totalCost; }
    public void setTotalCost(double totalCost) { this.totalCost = totalCost; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) {
        validateDates(startDate, this.endDate);
        this.startDate = startDate;
    }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) {
        validateDates(this.startDate, endDate);
        this.endDate = endDate;
    }

    public String toString(){
        return rentalId+ " - "+ customerId+ "|"+ vehicleId+ " - RS. "+ totalCost;
    }
}