package com.home.javabasics.services;

import com.home.javabasics.models.Employee;
import com.home.javabasics.models.FullTimeEmployee;
import com.home.javabasics.models.PartTimeEmployee;

public class EmployeeService {
    public Employee getEmployeeByType(String employeeType) {
        Employee employee = new Employee();

        if (employeeType.equals("FTE")) {
            employee = new FullTimeEmployee();
            employee.setId(101);
            employee.setName("Naga");
            employee.setHourlyRate(10);
            employee.setHoursWorked(10);
            employee.setEmployeeType(employeeType);
            ((FullTimeEmployee) employee).setBonus(500); //Down casting: setBonus() is available only in child class, employee object will not have it. Hence, cast parent obj to child obj.
        } else if (employeeType.equals("PTE")) {
            employee = new PartTimeEmployee(); //Up casting: casting child parent class. If not, this conflicts with line:12. You will have two different objects to return, and we can return only one obj back from getEmployeeType() method.
            employee.setId(1001);
            employee.setName("John");
            employee.setHoursWorked(10);
            employee.setHourlyRate(20);
            employee.setEmployeeType(employeeType);
            ((PartTimeEmployee) employee).setTravelAllowance(300); //Down casting
        }
        return employee;
    }
}
