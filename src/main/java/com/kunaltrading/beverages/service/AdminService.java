package com.kunaltrading.beverages.service;

import com.kunaltrading.beverages.model.Order;
import com.kunaltrading.beverages.model.Product;
import com.kunaltrading.beverages.repository.OrderRepository;
import com.kunaltrading.beverages.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    // ─── Dashboard Stats ───────────────────────────────────────────

    public long getTotalOrders() {
        return orderRepository.count();
    }

    public long getTotalProducts() {
        return productRepository.count();
    }

    public Double getTotalRevenue() {
        return orderRepository.findAll().stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();
    }

    // Products with stock below this threshold show a warning
    public List<Product> getLowStockProducts() {
        return productRepository.findByStockQuantityLessThan(50);
    }

    // ─── Product Management ────────────────────────────────────────

    // Pageable = Spring Data's built-in pagination object
    // page 0 = first page, size = items per page, sorted by name
    public Page<Product> getProductsPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        return productRepository.findAll(pageable);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Transactional
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // ─── Order Management ──────────────────────────────────────────

    public Page<Order> getOrdersPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return orderRepository.findAll(pageable);
    }

    @Transactional
    public Order updateOrderStatus(Long orderId, Order.OrderStatus newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));
        order.setStatus(newStatus);
        return orderRepository.save(order);
    }
}