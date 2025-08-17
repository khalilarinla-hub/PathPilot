package kdg.be.pathpilot.service;

import kdg.be.pathpilot.domain.GpsData;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface LocationService {
    //GpsData addGpsDistanceData(double latitude, double longitude, LocalDateTime timeStamp);
    GpsData addGpsData(double latitude, double longitude, LocalDateTime timeStamp, String serialNumber, boolean startFlag);
    GpsData getLatestLocation(int receiverId);
    List<GpsData> getAllLocations();
    List<GpsData> getLocationsByDate(String date);
    String getStreetName(double latitude, double longitude);
    List<GpsData> getLocationsForUserAndDate(int userId,LocalDate date);
    double getTotalDistanceTraveledForUserAndDate(int userId,LocalDate date);
    String getWalkDurationForUserAndDate(int userId,LocalDate date);
    String getStartStreetForUserAndDate(int userId,LocalDate date);
    String getEndStreetForUserAndDate(int userId,LocalDate date);




}
