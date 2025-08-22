package com.example.subseription.repository;

import com.example.subseription.entity.Recipe;
import com.example.subseription.entity.enums.ProfileStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RecipeRepository extends JpaRepository<Recipe,Long> {

    List<Recipe> findAll();

    List<Recipe> findByChef_ProfileStatus(ProfileStatus profileStatus);

    List<Recipe> findByChef_Id(Long chefId);

    Optional<Recipe> findById(Long id);


}
