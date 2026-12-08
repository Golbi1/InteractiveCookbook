package com.example.interactivecookbook.modles;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "recipes")
public class Recipe extends Element {

    private String name;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "recipe_id")
    @OrderColumn(name = "component_order")
    private List<Component> components = new ArrayList<>();

    public Recipe() {
    }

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

    public void setName(String name) {
        this.name = name;
    }

    public List<Component> getComponents() {
        return components;
    }
}