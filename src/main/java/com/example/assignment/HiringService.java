package com.example.assignment;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class HiringService {

    private final RestTemplate restTemplate = new RestTemplate();

    public void startProcess() {
        // 1) Call generateWebhook
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> requestBody = Map.of(
            "name", "yaswanth bopparaju",
            "regNo", "22BCE20211",
            "email", "yaswanthbopparaju@gmail.com"
        );

        ResponseEntity<Map> response = restTemplate.postForEntity(url, requestBody, Map.class);

        String webhookUrl  = (String) response.getBody().get("webhook");
        String accessToken = (String) response.getBody().get("accessToken");

        // 2) Your SQL solution (the one you pasted)
        String finalSql = "  SELECT\n" + //
                        "          MAX(p.AMOUNT) AS SALARY,\n" + //
                        "          e.FIRST_NAME || ' ' || e.LAST_NAME AS NAME,\n" + //
                        "          STRFTIME('%Y', 'now') - STRFTIME('%Y', e.DOB) - (STRFTIME('%m%d', 'now') < STRFTIME('%m%d', e.DOB)) AS AGE,\n" + //
                        "          d.DEPARTMENT_NAME\n" + //
                        "        FROM\n" + //
                        "          PAYMENTS AS p\n" + //
                        "        JOIN\n" + //
                        "          EMPLOYEE AS e\n" + //
                        "          ON p.EMP_ID = e.EMP_ID\n" + //
                        "        JOIN\n" + //
                        "          DEPARTMENT AS d\n" + //
                        "          ON e.DEPARTMENT = d.DEPARTMENT_ID\n" + //
                        "        WHERE\n" + //
                        "          STRFTIME('%d', p.PAYMENT_TIME) != '01'\n" + //
                        "        GROUP BY\n" + //
                        "          NAME,\n" + //
                        "          AGE,\n" + //
                        "          DEPARTMENT_NAME\n" + //
                        "        ORDER BY\n" + //
                        "          SALARY DESC\n" + //
                        "        LIMIT 1;";

        // 3) Submit SQL query
        Map<String, String> submitBody = Map.of("finalQuery", finalSql);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", accessToken); // per paper

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(submitBody, headers);

        ResponseEntity<String> submitResp = restTemplate.postForEntity(webhookUrl, entity, String.class);

        System.out.println("Response: " + submitResp.getBody());
    }
}
