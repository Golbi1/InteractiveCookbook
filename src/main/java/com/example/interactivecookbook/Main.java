package com.example.interactivecookbook;

import com.example.interactivecookbook.modles.*;

public class Main {

    public static void main(String[] args) {

        // Create cookbook
        Cookbook cookbook = new Cookbook("My Interactive Cookbook");

        // =========================
        // Recipe 1 - Pizza
        // =========================

        Recipe pizza = new Recipe("Pizza");

        // Component 1 - Dough
        Component dough = new Component("Dough");

        dough.add(new Ingredient("Flour", 300));
        dough.add(new Ingredient("Water", 200));
        dough.add(new Ingredient("Salt", 5));

        dough.add(new Instruction(
                "Mix all ingredients and knead the dough."
        ));

        dough.add(new Photo("dough.jpg"));
        dough.add(new Timer(600));

        // Component 2 - Topping
        Component topping = new Component("Topping");

        topping.add(new Ingredient("Tomato sauce", 100));
        topping.add(new Ingredient("Mozzarella", 150));

        topping.add(new Instruction(
                "Add tomato sauce and mozzarella."
        ));

        topping.add(new Photo("pizza.jpg"));
        topping.add(new Timer(900));

        // Add components to pizza
        pizza.add(dough);
        pizza.add(topping);

        // =========================
        // Recipe 2 - Pancakes
        // =========================

        Recipe pancakes = new Recipe("Pancakes");

        Component batter = new Component("Batter");

        batter.add(new Ingredient("Flour", 200));
        batter.add(new Ingredient("Milk", 250));
        batter.add(new Ingredient("Eggs", 100));
        batter.add(new Ingredient("Sugar", 30));

        batter.add(new Instruction(
                "Mix all ingredients in a bowl."
        ));

        batter.add(new Photo("pancakes.jpg"));
        batter.add(new Timer(300));

        pancakes.add(batter);

        // Add recipes to cookbook
        cookbook.add(pizza);
        cookbook.add(pancakes);

        // Display cookbook
        System.out.println("===== COOKBOOK =====");
        cookbook.print();

        // Pizza statistics
        System.out.println("\n===== PIZZA STATISTICS =====");

        System.out.println(
                "Total weight: " + pizza.getWeight() + " grams"
        );

        System.out.println(
                "Total time: " + pizza.getTime() + " seconds"
        );

        // Pancakes statistics
        System.out.println("\n===== PANCAKES STATISTICS =====");

        System.out.println(
                "Total weight: " + pancakes.getWeight() + " grams"
        );

        System.out.println(
                "Total time: " + pancakes.getTime() + " seconds"
        );

        // Cookbook statistics
        System.out.println("\n===== COOKBOOK STATISTICS =====");

        System.out.println(
                "Total weight: " + cookbook.getWeight() + " grams"
        );

        System.out.println(
                "Total time: " + cookbook.getTime() + " seconds"
        );
    }
}