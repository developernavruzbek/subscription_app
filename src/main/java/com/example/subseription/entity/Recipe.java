package com.example.subseription.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Recipe extends AbsEntity {

    private String title;
    private String description;
    @ManyToOne()
    private User chef;
}
