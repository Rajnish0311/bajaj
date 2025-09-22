package rajnish.bajaj_test.webhook.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import rajnish.bajaj_test.webhook.model.WebhookRequest;
import rajnish.bajaj_test.webhook.model.WebhookResponse;

import java.util.HashMap;
import java.util.Map;

@Service
public class WebhookService {

    private final RestTemplate restTemplate = new RestTemplate();

    // Step 1: Call generateWebhook API
    public WebhookResponse generateWebhook() {
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        WebhookRequest request = new WebhookRequest();
        request.setName("John Doe");
        request.setRegNo("0101Ec221102");
        request.setEmail("john@example.com");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<WebhookResponse> response = restTemplate.postForEntity(url, entity, WebhookResponse.class);

        return response.getBody();
    }

    // Step 2: Submit the SQL query to the webhook
    public void submitQuery(String sqlQuery, String webhookUrl, String accessToken) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        // ✅ Add Bearer prefix for JWT
        headers.set("Authorization", "Bearer " + accessToken);

        Map<String, String> body = new HashMap<>();
        body.put("finalQuery", sqlQuery);

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.exchange(webhookUrl, HttpMethod.POST, entity, String.class);

        System.out.println("Submission Response: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody());
    }
}
