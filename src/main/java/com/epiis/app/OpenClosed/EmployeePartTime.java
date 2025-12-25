/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.epiis.app.OpenClosed;

/**
 *
 * @author Frank Antoni
 */
public class EmployeePartTime implements Employee {
    private final String fullname;
    private final int hoursWorked;

    public EmployeePartTime(String fullname, int hoursWorked) {
        this.fullname = fullname;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public String getFullname() {
        return fullname;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculateMonthlySalary() {
        double hourValue = 20000;
        double salary = hourValue * hoursWorked;

        if (hoursWorked > 160) {
            double effortCompensation = 5000;
            int extraHours = hoursWorked - 160;
            salary += effortCompensation * extraHours;
        }
        return salary;
    }
}
