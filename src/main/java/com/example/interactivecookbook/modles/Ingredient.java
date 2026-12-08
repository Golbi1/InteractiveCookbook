package com.example.interactivecookbook.modles;

import jakarta.persistence.*;

@Entity
@Table(name = "ingredients")
public class Ingredient extends Element {

    private String name;
    private double grams;

    public Ingredient() {
    }

    public Ingredient(String name, double grams) {
        this.name = name;
        this.grams = grams;
    }

    @Override
    public void print() {
        System.out.println(
                "Ingredient: " + name + " - " + grams + " grams"
        );
    }

    @Override
    public double getWeight() {
        return grams;
    }

    public String getName() {
        return name;
    }

    public double getGrams() {
        return grams;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGrams(double grams) {
        this.grams = grams;
    }
}