package com.swapnil.warehouse.order;

import com.swapnil.warehouse.order.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.client.match.MockRestRequestMatchers;
import org.springframework.test.web.client.response.MockRestResponseCreators;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OrderIntegrationTest {

    @Autowired
    private TestRestTemplate testRestTemplate;

    @Autowired
    private RestTemplate restTemplate; // from AppConfig

    @Autowired
    private OrderRepository orderRepository;

    @Value("${inventory.base-url}")
    private String inventoryBaseUrl;

    private MockRestServiceServer mockServer;

    @BeforeEach
    void setUp() {
        mockServer = MockRestServiceServer.createServer(restTemplate);
        orderRepository.deleteAll();
    }

    @Test
    void placeOrder_success_whenInventoryReserves() {
        String getUrl = inventoryBaseUrl + "/inventory/1";
        String reserveUrl = inventoryBaseUrl + "/inventory/update";

        String successResponseJson = "{\n" +
                "  \"reserved\": true,\n" +
                "  \"reservedQuantity\": 3,\n" +
                "  \"message\": \"Reserved successfully\"\n" +
                "}";

        String inventoryLookupJson = "{\n" +
                "  \"productId\": 1,\n" +
                "  \"productName\": \"Apples\",\n" +
                "  \"availableQuantity\": 10,\n" +
                "  \"batches\": []\n" +
                "}";

        mockServer.expect(MockRestRequestMatchers.requestTo(getUrl))
                .andExpect(MockRestRequestMatchers.method(HttpMethod.GET))
                .andRespond(MockRestResponseCreators.withSuccess(inventoryLookupJson, MediaType.APPLICATION_JSON));
        mockServer.expect(MockRestRequestMatchers.requestTo(reserveUrl))
                .andExpect(MockRestRequestMatchers.method(HttpMethod.POST))
                .andRespond(MockRestResponseCreators.withSuccess(successResponseJson, MediaType.APPLICATION_JSON));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String requestBody = "{\n" +
                "  \"productId\": 1,\n" +
                "  \"quantity\": 3\n" +
                "}";

        ResponseEntity<Map> response = testRestTemplate.postForEntity("/order", new HttpEntity<>(requestBody, headers), Map.class);

        mockServer.verify();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(orderRepository.count()).isEqualTo(1);
    }

    @Test
    void placeOrder_failure_whenInventoryDoesNotReserve() {
        String getUrl = inventoryBaseUrl + "/inventory/1";
        String reserveUrl = inventoryBaseUrl + "/inventory/update";

        String failureResponseJson = "{\n" +
                "  \"reserved\": false,\n" +
                "  \"reservedQuantity\": 0,\n" +
                "  \"message\": \"Insufficient stock\"\n" +
                "}";

        String inventoryLookupJson = "{\n" +
                "  \"productId\": 1,\n" +
                "  \"productName\": \"Apples\",\n" +
                "  \"availableQuantity\": 5,\n" +
                "  \"batches\": []\n" +
                "}";

        mockServer.expect(MockRestRequestMatchers.requestTo(getUrl))
                .andExpect(MockRestRequestMatchers.method(HttpMethod.GET))
                .andRespond(MockRestResponseCreators.withSuccess(inventoryLookupJson, MediaType.APPLICATION_JSON));
        mockServer.expect(MockRestRequestMatchers.requestTo(reserveUrl))
                .andExpect(MockRestRequestMatchers.method(HttpMethod.POST))
                .andRespond(MockRestResponseCreators.withSuccess(failureResponseJson, MediaType.APPLICATION_JSON));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String requestBody = "{\n" +
                "  \"productId\": 1,\n" +
                "  \"quantity\": 999\n" +
                "}";

        ResponseEntity<Map> response = testRestTemplate.postForEntity("/order", new HttpEntity<>(requestBody, headers), Map.class);

        mockServer.verify();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(orderRepository.count()).isEqualTo(1);
    }
}
