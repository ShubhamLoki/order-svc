package com.loki.order_svc.controllers;

import com.loki.order_svc.services.OrderService;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.aop.support.AopUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.loki.order_svc.entiry.Order;
import com.loki.order_svc.records.OrderSuccess;
import com.loki.order_svc.records.OrderRecord;
import com.loki.order_svc.services.InventoryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final InventoryService inventoryService;

    public OrderController(InventoryService inventoryService, OrderService orderService) {
        this.inventoryService = inventoryService;
        this.orderService = orderService;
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

    @GetMapping("/all-inventory-asyn")
    public CompletableFuture<List<String>> getAllInventoryAsyn(@RequestParam Long prodId) {
        System.out.println(
                "Is Spring AOP Proxy: " +
                        AopUtils.isAopProxy(inventoryService));
        return inventoryService.getAllInventoryAsyn(prodId);
    }

    @GetMapping("/all-inventory-tpbh")
    public List<String> getInvBH(@RequestParam Long prodId) {
        System.out.println("/all-inventory-tpbh");
        return inventoryService.getAllInventoryAsynTP(prodId).join();
    }

    @PostMapping("/add")
    public OrderSuccess addOrder(@RequestBody OrderRecord order) throws Exception {
        Long orderId = orderService.createOrder(order);
        return new OrderSuccess(201, "Order is Successfuly created", orderId);
    }
    
    @PostMapping("/add-proxy")
    public OrderSuccess addOrderPx(@RequestBody OrderRecord order) throws Exception {
        Long orderId = orderService.callCreateOrder(order);
        return new OrderSuccess(201, "Order is Successfuly created", orderId);
    }

}
