package com.home.javabasics.models;

public class FullTimeEmployee extends Employee {
    private int bonus;

    public int getBonus() {
        return bonus;
    }

    public void setBonus(int bonus) {
        this.bonus = bonus;
    }

    @Override
    public int calculateSalary(){
        int salary = super.calculateSalary() + bonus;
        setSalary(salary);
        return salary;
    }


    @Override
    public String toString() {
        return super.toString() + ", FullTimeEmployee{" +
                "bonus=" + bonus +
                '}';
    }
}
