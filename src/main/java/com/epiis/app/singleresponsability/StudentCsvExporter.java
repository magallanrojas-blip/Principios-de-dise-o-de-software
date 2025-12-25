/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.epiis.app.singleresponsability;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
/**
 *
 * @author Frank Antoni
 */
public class StudentCsvExporter {

    public void export(List<Student> students, Path outputPath) {
        StringBuilder sb = new StringBuilder();
        sb.append("Id;Fullname;Grades\n");

        for (Student student : students) {
            String grades = student.getGrades()
                    .stream()
                    .map(String::valueOf)
                    .reduce((a, b) -> a + "|" + b)
                    .orElse("");

            sb.append(student.getId())
              .append(";")
              .append(student.getFullname())
              .append(";")
              .append(grades)
              .append("\n");
        }

        try {
            Files.write(outputPath, sb.toString().getBytes(StandardCharsets.UTF_16));
        } catch (IOException e) {
            throw new RuntimeException("Error exportando CSV: " + outputPath, e);
        }
    }
}
