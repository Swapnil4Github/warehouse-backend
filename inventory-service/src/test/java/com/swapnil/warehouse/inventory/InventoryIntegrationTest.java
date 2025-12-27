package com.swapnil.warehouse.inventory;

import com.swapnil.warehouse.inventory.dto.InventoryResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class InventoryIntegrationTest {

    @LocalServerPort
    int port;

    @Autowired
    TestRestTemplate restTemplate;

    @Test
    void getInventorySortedByExpiry() {
        String url = "http://localhost:" + port + "/inventory/1002";
        ResponseEntity<InventoryResponse> resp = restTemplate.getForEntity(url, InventoryResponse.class);
        assertEquals(200, resp.getStatusCode().value());
        InventoryResponse body = resp.getBody();
        assertNotNull(body);
        assertEquals(1002L, body.getProductId());
        assertNotNull(body.getBatches());
        assertTrue(body.getBatches().size() >= 1);
        // verify ascending order by expiry
        for (int i = 1; i < body.getBatches().size(); i++) {
            assertTrue(!body.getBatches().get(i).getExpiryDate().isBefore(body.getBatches().get(i-1).getExpiryDate()));
        }
    }
}
