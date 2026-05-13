package com.plurasight;

import java.time.LocalDate;

public class Vehicle extends Asset{

    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }
    @Override
    public double getValue(){
        int currentYear = LocalDate.now().getYear();
        int carTotalYear = currentYear - year;
        double depreciation = 0.0;
        if (carTotalYear <= 3 && carTotalYear >= 0){
            depreciation = 0.03;
        }else if (carTotalYear >= 4 && carTotalYear <= 6){
            depreciation = 0.06;
        } else if (carTotalYear >= 7 && carTotalYear <= 10) {
            depreciation = 0.08;
        } else if (carTotalYear >= 10) {
            return getOriginalCost() - 1000;
        }

        double cost = 0;
        for (int i = 0; i < carTotalYear; i++){
            cost -= cost * depreciation;
        }

        if (!(makeModel.contains("Honda")) && !(makeModel.contains("Toyota"))) {
            if (getOdometer() > 100000) {
                cost -= cost * 0.25;
            }
        }
        return cost;
    }
}
