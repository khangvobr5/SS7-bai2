package com.re.bookstore.controller;

import com.re.bookstore.model.Dish;
import com.re.bookstore.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {

    @Autowired
    private CategoryService categoryService;

    // DÙNG CHUNG CHO TẤT CẢ VIEW
    @ModelAttribute("categories")
    public List<String> getCategories() {
        return categoryService.getAll();
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    @GetMapping("/edit")
    public String showEditForm(Model model) {
        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống"));
        return "dish-edit";
    }

    @GetMapping("/search")
    public String showSearchPage() {
        return "dish-search";
    }
}