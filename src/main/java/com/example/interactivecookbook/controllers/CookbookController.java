package com.example.interactivecookbook.controllers;

import com.example.interactivecookbook.modles.*;
import com.example.interactivecookbook.services.CookbookService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/cookbooks")
public class CookbookController {

    private final CookbookService cookbookService;

    public CookbookController(CookbookService cookbookService) {
        this.cookbookService = cookbookService;
    }

    // ADD COOKBOOK
    @PostMapping
    public Cookbook addCookbook(@RequestParam("name") String name) {
        return cookbookService.addCookbook(name);
    }

    // ADD RECIPE
    @PostMapping("/{cookbookId}/recipes")
    public Recipe addRecipe(
            @PathVariable("cookbookId") Long cookbookId,
            @RequestParam("name") String name) {

        return cookbookService.addRecipe(cookbookId, name);
    }

    // ADD COMPONENT
    @PostMapping("/recipes/{recipeId}/components")
    public Component addComponent(
            @PathVariable("recipeId") Long recipeId,
            @RequestParam("name") String name) {

        return cookbookService.addComponent(recipeId, name);
    }

    // ADD INGREDIENT
    @PostMapping("/components/{componentId}/ingredients")
    public Element addIngredient(
            @PathVariable("componentId") Long componentId,
            @RequestParam("name") String name,
            @RequestParam("grams") double grams) {

        if (grams <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Grams must be positive");
        }

        return cookbookService.addElement(
                componentId, new Ingredient(name, grams));
    }

    // ADD INSTRUCTION
    @PostMapping("/components/{componentId}/instructions")
    public Element addInstruction(
            @PathVariable("componentId") Long componentId,
            @RequestParam("text") String text) {

        return cookbookService.addElement(
                componentId, new Instruction(text));
    }

    // ADD PHOTO
    @PostMapping("/components/{componentId}/photos")
    public Element addPhoto(
            @PathVariable("componentId") Long componentId,
            @RequestParam("url") String url) {

        return cookbookService.addElement(
                componentId, new Photo(url));
    }

    // ADD TIMER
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
}