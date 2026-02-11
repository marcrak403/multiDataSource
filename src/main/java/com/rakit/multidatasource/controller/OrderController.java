package com.rakit.multidatasource.controller;

import com.rakit.multidatasource.service.DatabaseSelector;
import com.rakit.multidatasource.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/{db}")
    public String addOrderItem(
            @PathVariable DatabaseSelector db,
            @RequestParam String orderNumber,
            @RequestParam String productName,
            @RequestParam BigDecimal price,
            @RequestParam Integer quantity) {
        
        return orderService.processOrder(db, orderNumber, productName, price, quantity);
    }
}
