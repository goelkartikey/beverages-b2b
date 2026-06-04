package com.kunaltrading.beverages.service;

import com.kunaltrading.beverages.dto.PlaceOrderRequest;
import com.kunaltrading.beverages.model.*;
import com.kunaltrading.beverages.repository.OrderRepository;
import com.kunaltrading.beverages.repository.ProductRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CartService cartService;

    @Transactional
    public Order placeOrder(User user, PlaceOrderRequest request, HttpSession session) {
        List<CartItem> cartItems = cartService.getCart(session);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = Order.builder()
                .user(user)
                .deliveryAddress(request.getDeliveryAddress())
                .notes(request.getNotes())
                .status(Order.OrderStatus.PENDING)
                .totalAmount(0.0)
                .build();

        double total = 0.0;

        for (CartItem cartItem : cartItems) {
            Product product = productRepository.findById(cartItem.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (product.getStockQuantity() < cartItem.getQuantity()) {
                throw new RuntimeException("Insufficient stock for: " + product.getName());
            }

            product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
            productRepository.save(product);

            double subtotal = cartItem.getPricePerUnit() * cartItem.getQuantity();
            OrderItem item = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(cartItem.getQuantity())
                    .priceAtTime(cartItem.getPricePerUnit())
                    .subtotal(subtotal)
                    .build();

            order.getItems().add(item);
            total += subtotal;
        }

        order.setTotalAmount(total);
        Order savedOrder = orderRepository.save(order);
        cartService.clearCart(session);
        return savedOrder;
    }

    // Uses JOIN FETCH — no lazy loading issue
    public Order getOrderById(Long id) {
        return orderRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new RuntimeException("Order not found: " + id));
    }

    // Uses JOIN FETCH — no lazy loading issue
    public List<Order> getOrdersForUser(User user) {
        return orderRepository.findByUserWithDetails(user);
    }
}