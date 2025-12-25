/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.epiis.app.singleresponsability;

import java.nio.file.Path;
import java.util.List;
/**
 *
 * @author Frank Antoni
 */
public class Main {
    public static void main(String[] args) {
        StudentRepository repo = new StudentRepository();
        StudentCsvExporter exporter = new StudentCsvExporter();

        List<Student> students = repo.getAll();
        exporter.export(students, Path.of("Students.csv"));

        System.out.println("Proceso Completado");
    }
}

