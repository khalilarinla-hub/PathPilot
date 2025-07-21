package kdg.be.pathpilot.controllers;

import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.service.HeatmapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class HeatmapController {

    @Autowired
    private HeatmapService heatmapService;

    @GetMapping("/api/heatmap-data")
    public Map<String, List<Double>> getHeatmapData(@RequestParam("receiverId") int receiverId) {
        List<GpsData> matchedGpsData = heatmapService.getMatchedGpsDataForCareReceiver(receiverId);
        List<Double> latitudeData = matchedGpsData.stream().map(GpsData::getLatitude).collect(Collectors.toList());
        List<Double> longitudeData = matchedGpsData.stream().map(GpsData::getLongitude).collect(Collectors.toList());

        Map<String, List<Double>> data = new HashMap<>();
        data.put("latitudeData", latitudeData);
        data.put("longitudeData", longitudeData);

        return data;
    }
}
