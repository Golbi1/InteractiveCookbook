package com.example.interactivecookbook.services;

import com.example.interactivecookbook.modles.*;
import com.example.interactivecookbook.repositories.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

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

    // ==================== ADD ====================

    public Cookbook addCookbook(String name) {

        Cookbook cookbook = new Cookbook(name);

        return cookbookRepository.saveAndFlush(cookbook);
    }

    public Recipe addRecipe(Long cookbookId, String name) {

        Cookbook cookbook = getCookbook(cookbookId);

        Recipe recipe = new Recipe(name);
        recipe = recipeRepository.saveAndFlush(recipe);

        cookbook.add(recipe);
        cookbookRepository.saveAndFlush(cookbook);

        return recipe;
    }

    public Component addComponent(Long recipeId, String name) {

        Recipe recipe = getRecipe(recipeId);

        Component component = new Component(name);
        component = componentRepository.saveAndFlush(component);

        recipe.add(component);
        recipeRepository.saveAndFlush(recipe);

        return component;
    }

    public Element addElement(Long componentId, Element element) {

        Component component = getComponent(componentId);

        element = elementRepository.saveAndFlush(element);

        component.add(element);
        componentRepository.saveAndFlush(component);

        return element;
    }

    // ==================== VIEW ====================

    @Transactional(readOnly = true)
    public List<Cookbook> getAllCookbooks() {
        return cookbookRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Cookbook getCookbook(Long id) {
        return cookbookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Cookbook not found"));
    }

    @Transactional(readOnly = true)
    public Recipe getRecipe(Long id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Recipe not found"));
    }

    @Transactional(readOnly = true)
    public Component getComponent(Long id) {
        return componentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Component not found"));
    }
}