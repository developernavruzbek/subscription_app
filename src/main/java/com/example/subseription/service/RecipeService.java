package com.example.subseription.service;

import com.example.subseription.dto.RecipeAddDTO;
import com.example.subseription.message.ResponseMessage;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
@Service
public interface RecipeService {

    ResponseMessage getAllRecipes(HttpSession session);

    ResponseMessage createRecipe(RecipeAddDTO recipeAddDTO, HttpSession session);

    ResponseMessage updateRecipe(RecipeAddDTO recipeAddDTO, Long recipeId, HttpSession session);

    ResponseMessage deleteRecipe(Long recipeId,HttpSession session);

    ResponseMessage getShefRecipes(Long chefId,HttpSession session);

    ResponseMessage getRecipe(Long recipeId, HttpSession session);

}
