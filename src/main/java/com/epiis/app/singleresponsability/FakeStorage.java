/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.epiis.app.singleresponsability;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Frank Antoni
 */
public class FakeStorage<T> {
    private final List<T> collection;

    public FakeStorage() {
        collection = new ArrayList<>();
    }

    public T add(T item) {
        collection.add(item);
        return item;
    }

    public T remove(T item) {
        collection.remove(item);
        return item;
    }

    public List<T> getAll() {
        return collection;
    }
}
