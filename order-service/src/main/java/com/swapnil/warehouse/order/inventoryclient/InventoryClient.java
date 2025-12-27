package com.swapnil.warehouse.order.inventoryclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class InventoryClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public InventoryClient(RestTemplate restTemplate,
                           @Value("${inventory.base-url:http://localhost:8081}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public InventoryResponse getInventory(Long productId) {
        String url = baseUrl + "/inventory/" + productId;
        return restTemplate.getForObject(url, InventoryResponse.class);
    }

    public UpdateInventoryResponse reserve(Long productId, int quantity) {
        String url = baseUrl + "/inventory/update";
        UpdateInventoryRequest req = new UpdateInventoryRequest(productId, quantity, "FEFO");
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<UpdateInventoryRequest> entity = new HttpEntity<>(req, headers);
        return restTemplate.postForObject(url, entity, UpdateInventoryResponse.class);
    }
}
