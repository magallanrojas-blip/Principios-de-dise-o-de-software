/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.epiis.app.singleresponsability;

import java.util.List;
/**
 *
 * @author Frank Antoni
 */
public class StudentRepository {

    private final FakeStorage<Student> storage;

    public StudentRepository() {
        this.storage = new FakeStorage<>();
        initData();
    }

    private void initData() {
        storage.add(new Student(1, "Pepito Pérez", List.of(3.0, 4.5)));
        storage.add(new Student(2, "Mariana Lopera", List.of(4.0, 5.0)));
        storage.add(new Student(3, "José Molina", List.of(2.0, 3.0)));
    }

    public List<Student> getAll() {
        return storage.getAll();
    }
}
