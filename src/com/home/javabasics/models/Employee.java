package com.home.javabasics.models;

public class Employee {
    private int id;
    private String name;
    private int hoursWorked;
    private int hourlyRate;
    private String employeeType;
    private int salary;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public int getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(int hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public String getEmployeeType() {
        return employeeType;
    }

    public void setEmployeeType(String employeeType) {
        this.employeeType = employeeType;
    }

    public int getSalary() {
        return salary;
    }

    void setSalary(int salary) {
        this.salary = salary;
    }

    public int calculateSalary(){
        int salary = hoursWorked * hourlyRate; // 10hrs * $10 = $100
        setSalary(salary);
        return salary;
    }


    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", hoursWorked=" + hoursWorked +
                ", hourlyRate=" + hourlyRate +
                ", employeeType='" + employeeType + '\'' +
                ", salary=" + salary +
                '}';
    }
}
