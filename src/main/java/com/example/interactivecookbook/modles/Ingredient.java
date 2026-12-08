package com.example.interactivecookbook.modles;

public class Ingredient implements Element {

    private String name;
    private double grams;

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
}