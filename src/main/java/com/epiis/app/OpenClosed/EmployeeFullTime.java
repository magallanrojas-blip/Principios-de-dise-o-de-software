/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.epiis.app.OpenClosed;

/**
 *
 * @author Frank Antoni
 */
public class EmployeeFullTime implements Employee {
    private final String fullname;
    private final int hoursWorked;

    public EmployeeFullTime(String fullname, int hoursWorked) {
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
        double hourValue = 30000;
        return hourValue * hoursWorked;
    }
}
