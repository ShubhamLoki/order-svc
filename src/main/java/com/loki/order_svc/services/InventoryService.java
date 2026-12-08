package com.loki.order_svc.services;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import com.loki.order_svc.client.InventoryClient;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;

import org.springframework.aop.support.AopUtils;
import org.springframework.retry.annotation.Backoff;

@Service
public class InventoryService {

    private final InventoryClient inventoryClient;

    // Add this constructor to resolve the error
    public InventoryService(InventoryClient inventoryClient) {
        this.inventoryClient = inventoryClient;
    }

    public String checkInventory() {
        return inventoryClient.checkInventory();
    }

    // @Retryable(retryFor = RuntimeException.class, maxAttempts = 3, backoff =
    // @Backoff(delay = 1000))
    // @RateLimiter(name = "InventoryService", fallbackMethod = "invFallbackMethod")
    // @CircuitBreaker(name = "inventoryService", fallbackMethod =
    // "invCBFallbackMethod")
    @Bulkhead(name = "inventoryService", fallbackMethod = "bhFallback", type = Bulkhead.Type.SEMAPHORE)
    public List<String> getAllInventory(Long prodId) {
        System.out.println("Get All Inventory retry: 1");
        return inventoryClient.getAllInventory(prodId);
    }

    @TimeLimiter(name = "inventoryService", fallbackMethod = "invTimeLimiterFallback")
    public CompletableFuture<List<String>> getAllInventoryAsyn(Long prodId) {
        System.out.println("Get All Inventory Asyn retry: 1");
        return CompletableFuture.supplyAsync(() -> inventoryClient.getAllInventoryAsyn(prodId));
    }

    @Bulkhead(name = "inventoryService", fallbackMethod = "threadPoolbhFallback", type = Bulkhead.Type.THREADPOOL)
    public CompletableFuture<List<String>> getAllInventoryAsynTP(Long prodId) {
        System.out.println("Get All Inventory Asyn retry: 1");
        return CompletableFuture.supplyAsync(() -> inventoryClient.getAllInventoryAsyn(prodId));
    }

    public CompletableFuture<List<String>> threadPoolbhFallback(Long prodId, Throwable throwable) {
        System.out.println("Thread Pool Bulkhead fallback");
        return CompletableFuture.completedFuture(Collections.emptyList());

    }

    public List<String> bhFallback(Long prodId, Throwable throwable) {
        System.out.println("Bulkhead fallback!");
        return Collections.emptyList();
    }

    public CompletableFuture<List<String>> invTimeLimiterFallback(Long prodId, Throwable throwable) {
        System.out.println("Time Limiter excuted!");
        return CompletableFuture.completedFuture(Collections.emptyList());
    }

    public List<String> invFallbackMethod(Long prodId, RequestNotPermitted exception) {
        System.out.println("Rate Limiter excuted!");
        return Collections.emptyList();
    }

    public List<String> invCBFallbackMethod(Long prodId, Throwable throwable) {
        System.out.println("Circuit breaker fall back excuted!");
        return Collections.emptyList();
    }

    public void checkProxy() {
        System.out.println(
                "Is Spring AOP Proxy: " + AopUtils.isAopProxy(this));
    }
}
