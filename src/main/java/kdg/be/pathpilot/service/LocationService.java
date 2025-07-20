package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.GpsData;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface LocationService {

     List<GpsData> getByUserId(int userId);

    GpsData addGpsData(double latitude, double longitude, LocalDateTime timeStamp);

    GpsData getLatestLocation();
    List<GpsData> getAllLocations();
    List<GpsData> getLocationsByDate(String date);
    GpsData getFirstLocation();
    GpsData getLastLocation();
    String getStreetName(double latitude, double longitude);
    List<GpsData> getLocationsForDate(LocalDate date);
    double getTotalDistanceTraveledForDate(LocalDate date);
    String getWalkDurationForDate(LocalDate date);
    String getStartStreetForDate(LocalDate date);
    String getEndStreetForDate(LocalDate date);




}
