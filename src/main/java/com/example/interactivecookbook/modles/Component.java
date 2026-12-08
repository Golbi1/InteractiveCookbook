package com.example.interactivecookbook.modles;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "components")
public class Component extends Element {

    private String name;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "component_id")
    @OrderColumn(name = "element_order")
    private List<Element> elements = new ArrayList<>();

    public Component() {
    }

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

    public void setName(String name) {
        this.name = name;
    }

    public List<Element> getElements() {
        return elements;
    }
}