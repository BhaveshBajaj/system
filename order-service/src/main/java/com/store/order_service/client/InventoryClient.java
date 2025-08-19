package com.store.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface InventoryClient {
    @PutMapping("/api/inventory/products/{id}/stock")
    void updateStock(@PathVariable("id") Long productId, @RequestParam("stock") Integer stock);
}
