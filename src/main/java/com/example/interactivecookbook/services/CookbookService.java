package com.example.interactivecookbook.services;

import com.example.interactivecookbook.modles.*;
import com.example.interactivecookbook.repositories.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CookbookService {

    private final CookbookRepository cookbookRepository;
    private final RecipeRepository recipeRepository;
    private final ComponentRepository componentRepository;
    private final ElementRepository elementRepository;

    public CookbookService(
            CookbookRepository cookbookRepository,
            RecipeRepository recipeRepository,
            ComponentRepository componentRepository,
            ElementRepository elementRepository) {

        this.cookbookRepository = cookbookRepository;
        this.recipeRepository = recipeRepository;
        this.componentRepository = componentRepository;
        this.elementRepository = elementRepository;
    }

    // ADD COOKBOOK
    public Cookbook addCookbook(String name) {

        Cookbook cookbook = new Cookbook(name);

        return cookbookRepository.saveAndFlush(cookbook);
    }

    // ADD RECIPE
    public Recipe addRecipe(Long cookbookId, String name) {

        Cookbook cookbook = cookbookRepository.findById(cookbookId)
                .orElseThrow(() ->
                        new RuntimeException("Cookbook not found"));

        Recipe recipe = new Recipe(name);

        recipe = recipeRepository.saveAndFlush(recipe);

        cookbook.add(recipe);
        cookbookRepository.saveAndFlush(cookbook);

        return recipe;
    }

    // ADD COMPONENT
    public Component addComponent(Long recipeId, String name) {

        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() ->
                        new RuntimeException("Recipe not found"));

        Component component = new Component(name);

        component = componentRepository.saveAndFlush(component);

        recipe.add(component);
        recipeRepository.saveAndFlush(recipe);

        return component;
    }

    // ADD ELEMENT (Ingredient, Instruction, Photo, Timer)
    public Element addElement(Long componentId, Element element) {

        Component component = componentRepository.findById(componentId)
                .orElseThrow(() ->
                        new RuntimeException("Component not found"));

        element = elementRepository.saveAndFlush(element);

        component.add(element);
        componentRepository.saveAndFlush(component);

        return element;
    }
}