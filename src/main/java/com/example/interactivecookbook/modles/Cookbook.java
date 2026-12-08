package com.example.interactivecookbook.modles;

import java.util.ArrayList;
import java.util.List;

public class Cookbook implements Element {

    private String name;
    private List<Recipe> recipes = new ArrayList<>();

    public Cookbook(String name) {
        this.name = name;
    }

    public void add(Recipe recipe) {
        recipes.add(recipe);
    }

    public void remove(Recipe recipe) {
        recipes.remove(recipe);
    }

    @Override
    public void print() {
        System.out.println("Cookbook: " + name);

        for (Recipe recipe : recipes) {
            recipe.print();
        }
    }

    @Override
    public double getWeight() {
        double total = 0;

        for (Recipe recipe : recipes) {
            total += recipe.getWeight();
        }

        return total;
    }

    @Override
    public int getTime() {
        int total = 0;

        for (Recipe recipe : recipes) {
            total += recipe.getTime();
        }

        return total;
    }

    public String getName() {
        return name;
    }

    public List<Recipe> getRecipes() {
        return recipes;
    }
}