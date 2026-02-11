package com.rakit.multidatasource.service;

import com.rakit.multidatasource.config.DatabaseContextHolder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderTransactionService transactionService;

    public String processOrder(DatabaseSelector db, String orderNumber, String productName, BigDecimal price, Integer quantity) {
        try {
            DatabaseContextHolder.setDatabase(db);
            return transactionService.performTransaction(orderNumber, productName, price, quantity);
        } finally {
            DatabaseContextHolder.clear();
        }
    }
}
