package com.loki.order_svc.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.loki.order_svc.config.InventoryFeignClientConfig;

@FeignClient(name = "inventory-svc", url = "${inventory-svc.url}", configuration = InventoryFeignClientConfig.class)
public interface InventoryClient {
    @GetMapping("/api/inventory/check")
    public String checkInventory();

    @GetMapping("/api/inventory/all")
    public List<String> getAllInventory(@RequestParam Long prodId);

    @GetMapping("/api/inventory/all-asyn")
    public List<String> getAllInventoryAsyn(@RequestParam Long prodId);

}
