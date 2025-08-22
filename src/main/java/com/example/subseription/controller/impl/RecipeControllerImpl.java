package com.example.subseription.controller.impl;

import com.example.subseription.controller.RecipeController;
import com.example.subseription.dto.RecipeAddDTO;
import com.example.subseription.message.ResponseMessage;
import com.example.subseription.service.RecipeService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RecipeControllerImpl implements RecipeController {
    private final RecipeService recipeService;
    @Override
    public ResponseEntity<?> getAllRecipes(HttpSession session) {
        ResponseMessage responseMessage = recipeService.getAllRecipes(session);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> createRecipe(RecipeAddDTO recipeAddDTO, HttpSession session) {
        ResponseMessage responseMessage = recipeService.createRecipe(recipeAddDTO,session);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> updateRecipe(RecipeAddDTO recipeAddDTO, Long recipeId, HttpSession session) {
        ResponseMessage responseMessage = recipeService.updateRecipe(recipeAddDTO, recipeId, session);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> deleteRecipe(Long recipeId, HttpSession session) {
        ResponseMessage responseMessage = recipeService.deleteRecipe(recipeId, session);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> getShefRecipes(Long chefId, HttpSession session) {
        ResponseMessage responseMessage = recipeService.getShefRecipes(chefId, session);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> getRecipe(Long recipeId, HttpSession session) {
        ResponseMessage responseMessage = recipeService.getRecipe(recipeId, session);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }
}
