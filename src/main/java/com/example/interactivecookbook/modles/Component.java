package com.example.interactivecookbook.modles;

import java.util.ArrayList;
import java.util.List;

public class Component implements Element {

    private String name;
    private List<Element> elements = new ArrayList<>();

    public Component(String name) {
        this.name = name;
    }

    public void add(Element element) {
        elements.add(element);
    }

    public void remove(Element element) {
        elements.remove(element);
    }

    @Override
    public void print() {
        System.out.println("Component: " + name);

        for (Element element : elements) {
            element.print();
        }
    }

    @Override
    public double getWeight() {
        double total = 0;

        for (Element element : elements) {
            total += element.getWeight();
        }

        return total;
    }

    @Override
    public int getTime() {
        int total = 0;

        for (Element element : elements) {
            total += element.getTime();
        }

        return total;
    }

    public String getName() {
        return name;
    }

    public List<Element> getElements() {
        return elements;
    }
}