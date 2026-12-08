package com.example.interactivecookbook.modles;

import java.util.ArrayList;
import java.util.List;

public class Recipe implements Element {

    private String name;
    private List<Component> components = new ArrayList<>();

    public Recipe(String name) {
        this.name = name;
    }

    public void add(Component component) {
        components.add(component);
    }

    public void remove(Component component) {
        components.remove(component);
    }

    @Override
    public void print() {
        System.out.println("Recipe: " + name);

        for (Component component : components) {
            component.print();
        }
    }

    @Override
    public double getWeight() {
        double total = 0;

        for (Component component : components) {
            total += component.getWeight();
        }

        return total;
    }

    @Override
    public int getTime() {
        int total = 0;

        for (Component component : components) {
            total += component.getTime();
        }

        return total;
    }

    public String getName() {
        return name;
    }

    public List<Component> getComponents() {
        return components;
    }
}