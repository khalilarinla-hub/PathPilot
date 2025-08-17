package kdg.be.pathpilot.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDate;
import java.util.Map;

@Service
public class ObstacleAnalysisService {

    private final RestTemplate restTemplate = new RestTemplate();

    public Map<String, Object> getCorrelationAnalysis(int caregiverId) {
        String url = UriComponentsBuilder.fromHttpUrl("http://10.134.178.166:5001/api/correlation-analysis") // "http://localhost:5000/api/correlation-analysis"
                .queryParam("caregiverId", caregiverId)
                .toUriString();

        return restTemplate.getForObject(url, Map.class);
    }

    public Map<String, Object> getObstacleReport(int caregiverId) {
        String url = UriComponentsBuilder.fromHttpUrl("http://10.134.178.166:5001/api/obstacle-report") // "http://localhost:5000/api/obstacle-report" while working locally
                .queryParam("caregiverId", caregiverId)
                .toUriString();

        return restTemplate.getForObject(url, Map.class);
    }
}
