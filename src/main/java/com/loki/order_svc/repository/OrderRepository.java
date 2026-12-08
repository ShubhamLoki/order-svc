package com.loki.order_svc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.loki.order_svc.entiry.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

}
