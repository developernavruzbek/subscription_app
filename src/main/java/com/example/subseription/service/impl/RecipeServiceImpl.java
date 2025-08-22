package com.example.subseription.service.impl;

import com.example.subseription.dto.RecipeAddDTO;
import com.example.subseription.dto.RecipeShowDTO;
import com.example.subseription.entity.Recipe;
import com.example.subseription.entity.Subscription;
import com.example.subseription.entity.User;
import com.example.subseription.entity.enums.ProfileStatus;
import com.example.subseription.entity.enums.Role;
import com.example.subseription.entity.enums.SubscriptionStatus;
import com.example.subseription.message.ResponseMessage;
import com.example.subseription.repository.RecipeRepository;
import com.example.subseription.repository.SubscriptionRepository;
import com.example.subseription.repository.UserRepository;
import com.example.subseription.service.RecipeService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service("recipeService")
public class RecipeServiceImpl implements RecipeService {
    private final RecipeRepository recipeRepository;
    private final SubscriptionRepository  subscriptionRepository;
    private final UserRepository userRepository;

    private RecipeShowDTO mapToShowDTO(Recipe recipe) {
        RecipeShowDTO dto = new RecipeShowDTO();
        dto.setId(recipe.getId());
        dto.setTitle(recipe.getTitle());
        dto.setDescription(recipe.getDescription());
        dto.setChefName(recipe.getChef().getUsername());
        return dto;
    }

    @Override
    public ResponseMessage getAllRecipes(HttpSession session) {

        User currentUser = (User) session.getAttribute("currentUser");

        List<Recipe>  openRecipes = recipeRepository.findByChef_ProfileStatus(ProfileStatus.OPEN);

        List<Subscription> activeSubscriptions = subscriptionRepository.findByUserIdAndStatus(currentUser.getId(), SubscriptionStatus.ACTIVE);

        List<Recipe> closedChefRecipes = activeSubscriptions
                .stream()
                .map(sub -> recipeRepository.findByChef_Id(sub.getChef().getId()))
                .flatMap(List::stream)
                .collect(Collectors.toList());

        List<Recipe> allRecipes = new ArrayList<>();
        allRecipes.addAll(openRecipes);
        allRecipes.addAll(closedChefRecipes);

        List<RecipeShowDTO> allRecipeShowDTO = allRecipes
                .stream()
                .map(this::mapToShowDTO)
                .collect(Collectors.toList());



        if (allRecipeShowDTO.isEmpty()) {
            return  ResponseMessage.builder().success(false).message("Recipes not yet available").data(null).build();
        }

        return ResponseMessage.builder().success(true).message("All recipes: ").data(allRecipeShowDTO).build();

/*
        List<Recipe> recipes = recipeRepository.findAll();
        if (recipes.isEmpty()) {
            return ResponseMessage.builder().success(false).message("Recipes not yet available").data(null).build();
        }
        List<RecipeShowDTO> recipeShowDTOS = recipes
                .stream()
                .map(this::mapToShowDTO)
                .collect(Collectors.toList());

        return ResponseMessage.builder().success(true).message("All recipes:   ").data(recipeShowDTOS).build();
 */

    }

    @Override
    public ResponseMessage createRecipe(RecipeAddDTO recipeAddDTO, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return ResponseMessage.builder().success(false).message("User not logged in").data(null).build();
        }

        if (!Objects.equals(Role.CHEF,currentUser.getRole())){
            return ResponseMessage.builder().success(false).message("You do not have rights to create a recipe").data(null).build();
        }

        Recipe recipe = new Recipe();
        recipe.setTitle(recipeAddDTO.getTitle());
        recipe.setDescription(recipeAddDTO.getDescription());
        recipe.setChef(currentUser);
        recipeRepository.save(recipe);

        return ResponseMessage.builder().success(true).message("Recipe created successfully").data(mapToShowDTO(recipe)).build();
    }

    @Override
    public ResponseMessage updateRecipe(RecipeAddDTO recipeAddDTO, Long recipeId, HttpSession session) {

        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return ResponseMessage.builder().success(false).message("User not logged in").data(null).build();
        }
        if(currentUser.getRole()==Role.USER){
            return ResponseMessage.builder().success(false).message("You do not have rights to update a recipe").data(null).build();
        }

        Optional<Recipe> recipe = recipeRepository.findById(recipeId);
        if (recipe.isEmpty()){
            return ResponseMessage.builder().success(false).message("Recipe not found").data(null).build();
        }
        if (!recipe.get().getChef().getId().equals(currentUser.getId())){
            return ResponseMessage.builder().success(false).message("You do not have rights to update a recipe").data(null).build();

        }

        Recipe recipe1 = recipe.get();

        if (recipeAddDTO.getTitle()!=null){
            recipe1.setTitle(recipeAddDTO.getTitle());
        }
        if (recipeAddDTO.getDescription()!=null){
            recipe1.setDescription(recipeAddDTO.getDescription());
        }
        recipeRepository.save(recipe1);


        return ResponseMessage.builder().success(true).message("Recipe updated successfully").data(mapToShowDTO(recipe1)).build();
    }

    @Override
    public ResponseMessage deleteRecipe(Long recipeId, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return ResponseMessage.builder().success(false).message("User not logged in").data(null).build();
        }
        if(currentUser.getRole()==Role.USER){
            return ResponseMessage.builder().success(false).message("You do not have rights to delete a recipe").data(null).build();
        }

        Optional<Recipe> recipe = recipeRepository.findById(recipeId);
        if (recipe.isEmpty()){
            return ResponseMessage.builder().success(false).message("Recipe not found").data(null).build();
        }

        if (!recipe.get().getChef().getId().equals(currentUser.getId())){
            return ResponseMessage.builder().success(false).message("You do not have rights to delete a recipe").data(null).build();

        }
        recipeRepository.deleteById(recipeId);


        return ResponseMessage.builder().success(true).message("Recipe deleted successfully").data(mapToShowDTO(recipe.get())).build();
    }

    @Override
    public ResponseMessage getShefRecipes(Long chefId, HttpSession session) {

        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return ResponseMessage.builder().success(false).message("User not logged in").data(null).build();
        }


        Optional<User> byChefId = userRepository.findById(chefId);

        if(byChefId.isEmpty() || Objects.equals(Role.USER,byChefId.get().getRole())){
            return ResponseMessage.builder().success(false).message("Chef not found").data(null).build();
        }

        if (Objects.equals(byChefId.get().getProfileStatus(),ProfileStatus.OPEN)){

            List<Recipe> byChefId1 = recipeRepository.findByChef_Id(chefId);

            if(byChefId1.isEmpty()){
                return ResponseMessage.builder().success(false).message("This chef has no recipes yet").data(null).build();
            }

            List<RecipeShowDTO> showShefIdRecipes = byChefId1.stream()
                    .map(this::mapToShowDTO)
                    .collect(Collectors.toList());

            return ResponseMessage.builder().success(true).message("Chef all recipes: ").data(showShefIdRecipes).build();
        }

        //List<Subscription> byActiveUserIdAndStatus = subscriptionRepository.findByUserIdAndStatus(currentUser.getId(), SubscriptionStatus.ACTIVE);

        Optional<Subscription> byUserIdAndChefId = subscriptionRepository.findByUserIdAndChefId(currentUser.getId(), chefId);
        if(byUserIdAndChefId.isEmpty()){
            return ResponseMessage.builder().success(false).message("Sorry, you are not subscribed to this cook").data(null).build();
        }
        if (!Objects.equals(byUserIdAndChefId.get().getStatus(),SubscriptionStatus.ACTIVE)){
            return ResponseMessage.builder().success(false).message("Sorry, you are not subscribed to this cook, or your subscription is inactive").data(null).build();

        }

        List<Recipe> byChefId1 = recipeRepository.findByChef_Id(chefId);
        if(byChefId1.isEmpty()){
            return ResponseMessage.builder().success(false).message("This chef has no recipes yet").data(null).build();

        }

        List<RecipeShowDTO> collect = byChefId1.stream()
                .map(this::mapToShowDTO)
                .collect(Collectors.toList());

        return ResponseMessage.builder().success(true).message(byChefId.get().getUsername().toUpperCase()+" all recipes : ").data(collect).build();
    }


    @Override
    public ResponseMessage getRecipe(Long recipeId, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return ResponseMessage.builder().success(false).message("User not logged in").data(null).build();
        }

        Optional<Recipe> recipeOpt = recipeRepository.findById(recipeId);
        if (recipeOpt.isEmpty()) {
            return ResponseMessage.builder().success(false).message("Recipe not found").data(null).build();
        }

        Recipe recipe = recipeOpt.get();
        Optional<User> recipeChefOpt = userRepository.findById(recipe.getChef().getId());
        if (recipeChefOpt.isEmpty()) {
            return ResponseMessage.builder().success(false).message("Chef not found").data(null).build();
        }

        User recipeChef = recipeChefOpt.get();
        if (recipeChef.getProfileStatus() == ProfileStatus.CLOSED) {
            Optional<Subscription> subOpt = subscriptionRepository.findByUserIdAndChefId(currentUser.getId(), recipeChef.getId());
            if (subOpt.isEmpty()) {
                return ResponseMessage.builder().success(false).message("You are not subscribed to this chef").data(null).build();
            }
            if (subOpt.get().getStatus() != SubscriptionStatus.ACTIVE) {
                return ResponseMessage.builder().success(false).message("Your subscription is inactive").data(null).build();
            }
        }

        return ResponseMessage.builder().success(true).message("Recipe found successfully").data(mapToShowDTO(recipe)).build();
    }

}
