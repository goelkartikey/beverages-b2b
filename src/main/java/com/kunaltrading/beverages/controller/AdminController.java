package com.kunaltrading.beverages.controller;

import com.kunaltrading.beverages.model.Order;
import com.kunaltrading.beverages.model.Product;
import com.kunaltrading.beverages.service.AdminService;
import com.kunaltrading.beverages.service.ProductService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")  // Entire controller is ADMIN only
public class AdminController {

    private final AdminService adminService;
    private final ProductService productService; 
    // ─── Dashboard ─────────────────────────────────────────────────

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("totalOrders", adminService.getTotalOrders());
        model.addAttribute("totalProducts", adminService.getTotalProducts());
        model.addAttribute("totalRevenue", adminService.getTotalRevenue());
        model.addAttribute("lowStockProducts", adminService.getLowStockProducts());
        return "admin/dashboard";
    }

    // ─── Product Management ────────────────────────────────────────

    @GetMapping("/products")
    public String products(
            @RequestParam(defaultValue = "0") int page,   // default first page
            @RequestParam(defaultValue = "10") int size,  // 10 items per page
            Model model) {
        model.addAttribute("productsPage", adminService.getProductsPaginated(page, size));
        model.addAttribute("categories", Product.Category.values());
        model.addAttribute("currentPage", page);
        return "admin/products";
    }

    @GetMapping("/products/new")
    public String newProductForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", Product.Category.values());
        return "admin/product-form";
    }

   

@GetMapping("/products/edit/{id}")
public String editProductForm(@PathVariable Long id, Model model) {
    model.addAttribute("product", productService.getProductById(id));
    model.addAttribute("categories", Product.Category.values());
    return "admin/product-form";
}

    @PostMapping("/products/save")
    public String saveProduct(@ModelAttribute Product product) {
        adminService.saveProduct(product);
        return "redirect:/admin/products?saved";
    }

    @PostMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        adminService.deleteProduct(id);
        return "redirect:/admin/products?deleted";
    }

    // ─── Order Management ──────────────────────────────────────────

    @GetMapping("/orders")
    public String orders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {
        model.addAttribute("ordersPage", adminService.getOrdersPaginated(page, size));
        model.addAttribute("allStatuses", Order.OrderStatus.values());
        model.addAttribute("currentPage", page);
        return "admin/orders";
    }

    @PostMapping("/orders/{id}/status")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam Order.OrderStatus status) {
        adminService.updateOrderStatus(id, status);
        return "redirect:/admin/orders?updated";
    }
}