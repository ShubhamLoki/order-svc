package com.loki.order_svc.controllers;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.aop.support.AopUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.loki.order_svc.services.InventoryService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final InventoryService inventoryService;

    public OrderController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/all")
    public String getOrders() {
        String isInStock = inventoryService.checkInventory();
        return "Hello, World! " + isInStock;
    }

    @GetMapping("/all-inventory") // CompletableFuture<
    public List<String> getAllInventory(@RequestParam Long prodId) {
        System.out.println(
                "Is Spring AOP Proxy: " +
                        AopUtils.isAopProxy(inventoryService));
        return inventoryService.getAllInventory(prodId);
    }

}
