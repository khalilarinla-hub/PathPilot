package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.domain.LocationData;
import kdg.be.pathpilot.domain.Obstacle;
import kdg.be.pathpilot.repository.GpsLocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationService {
    private final GpsLocationRepository locationRepository;

    public LocationService(GpsLocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }


    public GpsData addGpsData(double latitude, double longitude, String time) {
        GpsData newGps = new GpsData();
        newGps.setLatitude(latitude);
        newGps.setLongitude(longitude);
        newGps.setTime(time);
        locationRepository.save(newGps);
        return newGps;
    }


    public GpsData getLatestLocation(){
        GpsData latestGps = locationRepository.findFirstByOrderByIdDesc();
        return latestGps;
    }

    public List<GpsData> getAllLocations() {
        return locationRepository.findAll();
    }





}
