package com.loki.order_svc.services;

import org.springframework.aop.support.AopUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.loki.order_svc.entiry.Order;
import com.loki.order_svc.records.OrderRecord;
import com.loki.order_svc.repository.OrderRepository;


@Service
public class OrderService {

    private OrderRepository orderRepository;
    private InventoryService inventoryService;

    public OrderService(OrderRepository orderRepository, InventoryService inventoryService) {
        this.orderRepository  = orderRepository;
        this.inventoryService  = inventoryService;
    }

    // Self invocation - bypass spring proxy - so rollback will not happen
    public Long callCreateOrder(OrderRecord order) throws Exception {
        return createOrder(order);
    }

    @Transactional (rollbackFor = Exception.class)
    public Long createOrder(OrderRecord order) throws Exception {
        Order eOrder = new Order(null, order.productName(), order.quantity());
        Order nOrder =  orderRepository.save(eOrder);
        System.out.println(
            "Is Spring AOP Proxy: " +
                    AopUtils.isAopProxy(orderRepository));
        // throwing checked exception - Transactional will not rollback unless you add
        // rollbackFor = Exception.class
        // if (true) {
        //     throw new Exception(
        //         "Payment failed"
        //     );
        // }
        return nOrder.getId();
    }
}
