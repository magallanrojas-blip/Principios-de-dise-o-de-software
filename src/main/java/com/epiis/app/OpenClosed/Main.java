/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.epiis.app.OpenClosed;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Frank Antoni
 */
public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        employees.add(new EmployeeFullTime("Pepito Pérez", 160));
        employees.add(new EmployeePartTime("Manuel Lopera", 180));

        calculateSalaryMonthly(employees);
    }

    static void calculateSalaryMonthly(List<Employee> employees) {
        for (Employee employee : employees) {
            double salary = employee.calculateMonthlySalary();
            System.out.printf("Empleado: %s, Pago: %.1f%n", employee.getFullname(), salary);
        }
    }
}

