package com.example.ShareMyRecipe.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/recipes")
public class receipeController {

        @GetMapping("/recipes") 
        public String getRecipes() {
        return "Hello, Recipes!";
    }

}
