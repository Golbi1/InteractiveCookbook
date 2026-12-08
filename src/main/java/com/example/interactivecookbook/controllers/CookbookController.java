package com.example.interactivecookbook.controllers;

import com.example.interactivecookbook.modles.*;
import com.example.interactivecookbook.services.CookbookService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cookbooks")
public class CookbookController {

    private final CookbookService cookbookService;

    public CookbookController(CookbookService cookbookService) {
        this.cookbookService = cookbookService;
    }

    // ==================== ADD ====================

    @PostMapping
    public Cookbook addCookbook(
            @RequestParam("name") String name) {

        return cookbookService.addCookbook(name);
    }

    @PostMapping("/{cookbookId}/recipes")
    public Recipe addRecipe(
            @PathVariable("cookbookId") Long cookbookId,
            @RequestParam("name") String name) {

        return cookbookService.addRecipe(cookbookId, name);
    }

    @PostMapping("/recipes/{recipeId}/components")
    public Component addComponent(
            @PathVariable("recipeId") Long recipeId,
            @RequestParam("name") String name) {

        return cookbookService.addComponent(recipeId, name);
    }

    @PostMapping("/components/{componentId}/ingredients")
    public Element addIngredient(
            @PathVariable("componentId") Long componentId,
            @RequestParam("name") String name,
            @RequestParam("grams") double grams) {

        if (!Double.isFinite(grams) || grams <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Grams must be positive");
        }

        return cookbookService.addElement(
                componentId, new Ingredient(name, grams));
    }

    @PostMapping("/components/{componentId}/instructions")
    public Element addInstruction(
            @PathVariable("componentId") Long componentId,
            @RequestParam("text") String text) {

        return cookbookService.addElement(
                componentId, new Instruction(text));
    }

    @PostMapping("/components/{componentId}/photos")
    public Element addPhoto(
            @PathVariable("componentId") Long componentId,
            @RequestParam("url") String url) {

        return cookbookService.addElement(
                componentId, new Photo(url));
    }

    @PostMapping("/components/{componentId}/timers")
    public Element addTimer(
            @PathVariable("componentId") Long componentId,
            @RequestParam("seconds") int seconds) {

        if (seconds <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Seconds must be positive");
        }

        return cookbookService.addElement(
                componentId, new Timer(seconds));
    }

    // ==================== VIEW ====================

    @GetMapping
    public List<Cookbook> getAllCookbooks() {
        return cookbookService.getAllCookbooks();
    }

    @GetMapping("/{id}")
    public Cookbook getCookbook(
            @PathVariable("id") Long id) {

        return cookbookService.getCookbook(id);
    }

    @GetMapping("/recipes/{id}")
    public Recipe getRecipe(
            @PathVariable("id") Long id) {

        return cookbookService.getRecipe(id);
    }

    @GetMapping("/components/{id}")
    public Component getComponent(
            @PathVariable("id") Long id) {

        return cookbookService.getComponent(id);
    }

    // ==================== SUMMARY ====================

    @GetMapping("/{id}/summary")
    public Map<String, Object> getCookbookSummary(
            @PathVariable("id") Long id) {

        return cookbookService.getCookbookSummary(id);
    }

    @GetMapping("/recipes/{id}/summary")
    public Map<String, Object> getRecipeSummary(
            @PathVariable("id") Long id) {

        return cookbookService.getRecipeSummary(id);
    }

    @GetMapping("/components/{id}/summary")
    public Map<String, Object> getComponentSummary(
            @PathVariable("id") Long id) {

        return cookbookService.getComponentSummary(id);
    }
}