package com.example.subseription.controller;

import com.example.subseription.dto.RecipeAddDTO;
import com.example.subseription.entity.Recipe;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/recipe")
public interface RecipeController {

    @GetMapping("/all-recipe")
    ResponseEntity<?> getAllRecipes(HttpSession session);

    @PostMapping("/create-recipe")
    ResponseEntity<?> createRecipe(@RequestBody RecipeAddDTO recipeAddDTO, HttpSession session);

    @PutMapping("/update-recipe")
    ResponseEntity<?> updateRecipe(@RequestBody RecipeAddDTO recipeAddDTO, @RequestParam Long recipeId, HttpSession session);

    @DeleteMapping("/delete-recipe")
    ResponseEntity<?> deleteRecipe(@RequestParam Long recipeId,HttpSession session);

    @GetMapping("/shef-recipes")
    ResponseEntity<?> getShefRecipes(@RequestParam Long chefId,HttpSession session);

    @GetMapping("/get-recipe")
    ResponseEntity<?> getRecipe(@RequestParam Long recipeId, HttpSession session);

}
