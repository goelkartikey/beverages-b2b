package com.kunaltrading.beverages.service;

import com.kunaltrading.beverages.model.CartItem;
import com.kunaltrading.beverages.model.Product;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private static final String CART_KEY = "cart";

    private final ProductService productService;

    // Get cart from session (or empty list)
    @SuppressWarnings("unchecked")
    public List<CartItem> getCart(HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute(CART_KEY);
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute(CART_KEY, cart);
        }
        return cart;
    }

    // Add product to cart or increase quantity if already there
    public void addToCart(HttpSession session, Long productId, int quantity) {
        List<CartItem> cart = getCart(session);
        Product product = productService.getProductById(productId);

        Optional<CartItem> existing = cart.stream()
                .filter(item -> item.getProductId().equals(productId))
                .findFirst();

        if (existing.isPresent()) {
            // Already in cart — just increase quantity
            existing.get().setQuantity(existing.get().getQuantity() + quantity);
        } else {
            // New item — add to cart
            cart.add(CartItem.builder()
                    .productId(product.getId())
                    .productName(product.getName())
                    .pricePerUnit(product.getPricePerUnit())
                    .quantity(quantity)
                    .build());
        }

        session.setAttribute(CART_KEY, cart);
    }

    public void removeFromCart(HttpSession session, Long productId) {
        List<CartItem> cart = getCart(session);
        cart.removeIf(item -> item.getProductId().equals(productId));
        session.setAttribute(CART_KEY, cart);
    }

    public void updateQuantity(HttpSession session, Long productId, int quantity) {
        List<CartItem> cart = getCart(session);
        if (quantity <= 0) {
            removeFromCart(session, productId);
            return;
        }
        cart.stream()
                .filter(item -> item.getProductId().equals(productId))
                .findFirst()
                .ifPresent(item -> item.setQuantity(quantity));
        session.setAttribute(CART_KEY, cart);
    }

    public void clearCart(HttpSession session) {
        session.removeAttribute(CART_KEY);
    }

    public Double getCartTotal(HttpSession session) {
        return getCart(session).stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();
    }

    public int getCartCount(HttpSession session) {
        return getCart(session).stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }
}