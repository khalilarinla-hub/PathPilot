package kdg.be.pathpilot.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class ObstacleAnalysisService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String BASE_URL = "http://10.134.178.166:5000/api";

    public Map<String, Object> getCorrelationAnalysis() {
        String url = BASE_URL + "/correlation-analysis";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
        return response.getBody();
    }

    public Map<String, Object> getObstacleAnalysisReport() {
        String url = BASE_URL + "/obstacle-report";
        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
        return response.getBody(); // Return the fetched data
    }

}
