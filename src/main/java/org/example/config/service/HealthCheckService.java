package org.example.config.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class HealthCheckService {

    private static final Logger logger = LoggerFactory.getLogger(HealthCheckService.class);

    private final RestTemplate restTemplate;

    // Target Spring Boot app endpoint
    private static final String TARGET_URL = "http://localhost:8080/health";
    // or any custom endpoint: http://localhost:8081/api/status

    public HealthCheckService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Runs every 10 minutes
     */
    @Scheduled(fixedRate = 1 * 60 * 1000)
    public void checkHealth() {
        try {
            ResponseEntity<String> response =
                    restTemplate.getForEntity(TARGET_URL, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                logger.info("✅ Target application is UP");
            } else {
                logger.warn("⚠️ Target application is DOWN. Status: {}",
                        response.getStatusCode());
            }

        } catch (Exception ex) {
            logger.error("❌ Target application is DOWN. Error: {}", ex.getMessage());
        }
    }
}
