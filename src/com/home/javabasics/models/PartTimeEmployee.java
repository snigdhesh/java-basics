package com.home.javabasics.models;

public class PartTimeEmployee extends Employee {
    private int travelAllowance;

    public int getTravelAllowance() {
        return travelAllowance;
    }

    public void setTravelAllowance(int travelAllowance) {
        this.travelAllowance = travelAllowance;
    }

    @Override
    public int calculateSalary(){
        int salary = super.calculateSalary() + travelAllowance;
        setSalary(salary);
        return salary;
    }


    @Override
    public String toString() {
        return super.toString() + ", PartTimeEmployee{" +
                "travelAllowance=" + travelAllowance +
                '}';
    }
}
