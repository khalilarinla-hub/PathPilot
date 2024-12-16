package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.GpsData;
import kdg.be.pathpilot.repository.GpsLocationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LocationService {
    private final GpsLocationRepository locationRepository;

    public LocationService(GpsLocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }


    public GpsData addGpsData(double latitude, double longitude, LocalDateTime timeStamp) {
        GpsData newGps = new GpsData();
        newGps.setLatitude(latitude);
        newGps.setLongitude(longitude);
        newGps.setTime(timeStamp);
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

    public List<GpsData> getLocationsByDate(String date) {
        LocalDate startOfDay = LocalDate.parse(date);
        LocalDateTime start = startOfDay.atStartOfDay();
        LocalDateTime end = startOfDay.atTime(23, 59, 59);

        return locationRepository.findByTimeBetween(start, end);
    }
}
