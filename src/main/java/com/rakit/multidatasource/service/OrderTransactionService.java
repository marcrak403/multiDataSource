package com.rakit.multidatasource.service;

import com.rakit.multidatasource.config.DatabaseContextHolder;
import com.rakit.multidatasource.model.Order;
import com.rakit.multidatasource.model.OrderItem;
import com.rakit.multidatasource.repository.OrderItemRepository;
import com.rakit.multidatasource.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class OrderTransactionService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    @Transactional
    public String performTransaction(String orderNumber, String productName, BigDecimal price, Integer quantity) {
        // 1. GET: get an order or create a new one
        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseGet(() -> orderRepository.save(new Order(orderNumber)));

        // 2. INSERT: add new item to order
        OrderItem newItem = new OrderItem(order, productName, price, quantity);
        orderItemRepository.save(newItem);

        // 3. UPDATE: update order total amount
        BigDecimal addedValue = price.multiply(BigDecimal.valueOf(quantity));
        BigDecimal currentTotal = order.getTotalAmount() == null ? BigDecimal.ZERO : order.getTotalAmount();
        order.setTotalAmount(currentTotal.add(addedValue));
        
        orderRepository.save(order);
        
        return String.format("Success! DB: %s | Order: %s | New total amount: %s",
                DatabaseContextHolder.getDatabase(), orderNumber, order.getTotalAmount());
    }
}
