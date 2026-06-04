package com.kunaltrading.beverages.controller;

import com.kunaltrading.beverages.dto.PlaceOrderRequest;
import com.kunaltrading.beverages.model.Order;
import com.kunaltrading.beverages.model.User;
import com.kunaltrading.beverages.service.OrderService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    // Show checkout page
    @GetMapping("/checkout")
    public String checkoutPage(Model model) {
        model.addAttribute("orderRequest", new PlaceOrderRequest());
        return "orders/checkout";
    }

    // Place order
    @PostMapping("/place")
    public String placeOrder(@Valid @ModelAttribute("orderRequest") PlaceOrderRequest request,
                             BindingResult bindingResult,
                             // @AuthenticationPrincipal injects the currently logged-in user
                             @AuthenticationPrincipal User user,
                             HttpSession session,
                             Model model) {

        if (bindingResult.hasErrors()) {
            return "orders/checkout";
        }

        try {
            Order order = orderService.placeOrder(user, request, session);
            return "redirect:/orders/" + order.getId() + "?success";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "orders/checkout";
        }
    }

    // Order confirmation / detail page
    @GetMapping("/{id}")
    public String orderDetail(@PathVariable Long id,
                              @AuthenticationPrincipal User user,
                              Model model) {
        Order order = orderService.getOrderById(id);

        // Security check: buyers can only see their own orders
        if (!order.getUser().getId().equals(user.getId())
                && !user.getRole().equals(User.Role.ADMIN)) {
            return "redirect:/orders?denied";
        }

        model.addAttribute("order", order);
        return "orders/detail";
    }

    @GetMapping("/{id}/invoice")
public String invoice(@PathVariable Long id,
                      @AuthenticationPrincipal User user,
                      Model model) {
    Order order = orderService.getOrderById(id);

    // Security: only owner or admin can view invoice
    if (!order.getUser().getId().equals(user.getId())
            && !user.getRole().equals(User.Role.ADMIN)) {
        return "redirect:/orders?denied";
    }

    model.addAttribute("order", order);
    return "orders/invoice";
}

    // My Orders page
    @GetMapping("/my-orders")
    public String myOrders(@AuthenticationPrincipal User user, Model model) {
        model.addAttribute("orders", orderService.getOrdersForUser(user));
        return "orders/my-orders";
    }
}