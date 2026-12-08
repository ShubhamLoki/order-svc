package com.loki.order_svc.records;

public record OrderSuccess(Integer status, String message, Long orderId) {
    
}
