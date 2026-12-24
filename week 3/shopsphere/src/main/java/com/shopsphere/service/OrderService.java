package com.shopsphere.service;
import com.shopsphere.exception.ResourceNotFoundException;
import com.shopsphere.entity.Order;
import com.shopsphere.entity.OrderItem;
import com.shopsphere.entity.Product;
import com.shopsphere.repository.OrderRepository;
import com.shopsphere.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    // Place a new order
    @Transactional
    public Order placeOrder(List<OrderItem> requestedItems) {

        if (requestedItems == null || requestedItems.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }

        // Combine quantities if the same product appears multiple times
        Map<Long, Integer> requiredStock = new LinkedHashMap<>();

        for (OrderItem item : requestedItems) {

            if (item.getProduct() == null ||
                    item.getProduct().getId() == null) {
                throw new IllegalArgumentException("Product ID is required");
            }

            if (item.getQuantity() == null || item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than zero");
            }

            Long productId = item.getProduct().getId();

            requiredStock.merge(productId, item.getQuantity(), Integer::sum);
        }

        // Validate stock availability for every product
        for (Map.Entry<Long, Integer> entry : requiredStock.entrySet()) {

            Product product = productRepository.findById(entry.getKey())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Product not found with id: " + entry.getKey()));

            if (product.getStockQuantity() < entry.getValue()) {
                throw new IllegalArgumentException(
                        "Insufficient stock for product: " + product.getName());
            }
        }

        // Create the order
        Order order = new Order(LocalDateTime.now(), "PENDING");

        // Add items and update stock
        for (Map.Entry<Long, Integer> entry : requiredStock.entrySet()) {

            Product product = productRepository.findById(entry.getKey())
                    .orElseThrow(() ->
                            new RuntimeException("Product not found: " + entry.getKey()));

            int quantity = entry.getValue();

            product.setStockQuantity(product.getStockQuantity() - quantity);

            OrderItem orderItem = new OrderItem(
                    product,
                    quantity,
                    product.getPrice(),
                    order
            );

            order.getItems().add(orderItem);
        }

        return orderRepository.save(order);
    }

    // Get all orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get order by ID
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order not found with id: " + id));
    }
}