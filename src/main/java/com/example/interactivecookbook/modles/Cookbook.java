package com.example.interactivecookbook.modles;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cookbooks")
public class Cookbook extends Element {

    private String name;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "cookbook_id")
    @OrderColumn(name = "recipe_order")
    private List<Recipe> recipes = new ArrayList<>();

    public Cookbook() {
    }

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

    public void setName(String name) {
        this.name = name;
    }

    public List<Recipe> getRecipes() {
        return recipes;
    }
}