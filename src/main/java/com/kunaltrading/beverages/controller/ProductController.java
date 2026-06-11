package com.kunaltrading.beverages.controller;

import com.kunaltrading.beverages.model.Product;
import com.kunaltrading.beverages.service.ProductService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;


@Controller                     
@RequiredArgsConstructor
@RequestMapping("/products")
@Tag(name = "Products", description = "Browse and search products")
public class ProductController {

    private final ProductService productService;

    
    @GetMapping
    @Operation(summary = "List all products", description = "Supports keyword search and category filter")
    public String listProducts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Product.Category category,
            Model model   // Model passes data to the Thymeleaf template
    ) {
        List<Product> products;

        if (keyword != null && !keyword.isEmpty()) {
            products = productService.searchProducts(keyword);
        } else if (category != null) {
            products = productService.getByCategory(category);
        } else {
            products = productService.getAllProducts();
        }

        model.addAttribute("products", products);
        model.addAttribute("categories", Product.Category.values());
        model.addAttribute("selectedCategory", category);
        model.addAttribute("keyword", keyword);

        return "products/list";  // → templates/products/list.html
    }

    
    @GetMapping("/{id}")
    @Operation(summary = "Get product details by ID")
    public String productDetail(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.getProductById(id));
        return "products/detail"; // → templates/products/detail.html
    }
}