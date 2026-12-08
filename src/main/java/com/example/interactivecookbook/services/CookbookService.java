package com.example.interactivecookbook.services;

import com.example.interactivecookbook.modles.*;
import com.example.interactivecookbook.repositories.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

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

    // ==================== SUMMARY ====================

    @Transactional(readOnly = true)
    public Map<String, Object> getCookbookSummary(Long id) {

        Cookbook cookbook = getCookbook(id);

        int recipeCount = cookbook.getRecipes().size();
        int componentCount = 0;
        int elementCount = 0;

        for (Recipe recipe : cookbook.getRecipes()) {

            componentCount += recipe.getComponents().size();

            for (Component component : recipe.getComponents()) {
                elementCount += component.getElements().size();
            }
        }

        Map<String, Object> summary = new LinkedHashMap<>();

        summary.put("id", cookbook.getId());
        summary.put("name", cookbook.getName());
        summary.put("totalWeight", cookbook.getWeight());
        summary.put("totalTime", cookbook.getTime());
        summary.put("totalMinutes", cookbook.getTime() / 60.0);
        summary.put("recipeCount", recipeCount);
        summary.put("componentCount", componentCount);
        summary.put("elementCount", elementCount);

        return summary;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getRecipeSummary(Long id) {

        Recipe recipe = getRecipe(id);

        int elementCount = 0;

        for (Component component : recipe.getComponents()) {
            elementCount += component.getElements().size();
        }

        Map<String, Object> summary = new LinkedHashMap<>();

        summary.put("id", recipe.getId());
        summary.put("name", recipe.getName());
        summary.put("totalWeight", recipe.getWeight());
        summary.put("totalTime", recipe.getTime());
        summary.put("totalMinutes", recipe.getTime() / 60.0);
        summary.put("componentCount", recipe.getComponents().size());
        summary.put("elementCount", elementCount);

        return summary;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getComponentSummary(Long id) {

        Component component = getComponent(id);

        Map<String, Object> summary = new LinkedHashMap<>();

        summary.put("id", component.getId());
        summary.put("name", component.getName());
        summary.put("totalWeight", component.getWeight());
        summary.put("totalTime", component.getTime());
        summary.put("totalMinutes", component.getTime() / 60.0);
        summary.put("elementCount", component.getElements().size());

        return summary;
    }
}