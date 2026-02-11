package com.rakit.multidatasource.controller;

import com.rakit.multidatasource.config.DatabaseSelector;
import com.rakit.multidatasource.dto.OrderRequest;
import com.rakit.multidatasource.dto.OrderResponse;
import com.rakit.multidatasource.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/{db}")
    public OrderResponse addOrderItem(
            @PathVariable DatabaseSelector db,
            @RequestBody OrderRequest request) {
        
        return orderService.processOrder(
                db, 
                request.getOrderNumber(), 
                request.getProductName(), 
                request.getPrice(), 
                request.getQuantity()
        );
    }
}
