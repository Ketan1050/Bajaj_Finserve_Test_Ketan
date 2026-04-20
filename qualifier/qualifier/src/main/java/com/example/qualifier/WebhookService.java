package com.example.qualifier;

import com.example.qualifier.model.WebhookRequest;
import com.example.qualifier.model.WebhookResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class WebhookService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String GENERATE_URL =
        "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

    public void execute() {
    
        WebhookRequest request = new WebhookRequest(
            "Ketan", "ADT23SOCB0514", "	ketanbhendarkar2002@gmail.com"
        );

        ResponseEntity<WebhookResponse> response =
            restTemplate.postForEntity(GENERATE_URL, request, WebhookResponse.class);

        String webhookUrl = response.getBody().getWebhook();
        String accessToken = response.getBody().getAccessToken();

        System.out.println("Webhook URL: " + webhookUrl);
        System.out.println("Access Token: " + accessToken);


        String finalQuery = "String finalQuery = \"SELECT e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME, COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT FROM EMPLOYEE e1 JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT AND e2.DOB > e1.DOB GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME ORDER BY e1.EMP_ID DESC\";";

 
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> body = Map.of("finalQuery", finalQuery);
        HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);

        ResponseEntity<String> result =
            restTemplate.postForEntity(webhookUrl, entity, String.class);

        System.out.println("Response: " + result.getStatusCode());
       
    }
}