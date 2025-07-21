package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.GpsData;

import java.util.List;

public interface HeatmapService {


    List<GpsData> getMatchedGpsDataForCareReceiver(int receiverId);

}
