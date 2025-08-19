package kdg.be.pathpilot.dto;

import java.time.LocalDateTime;

public class GpsDistanceDto {


    private double latitude;
    private double longitude;
    private LocalDateTime time;
    private String serialNumber;
    private boolean startFlag;
    private double distance;
    private boolean emergencyTrigger;

    public boolean isEmergencyTrigger() {
        return emergencyTrigger;
    }

    public void setEmergencyTrigger(boolean emergencyTrigger) {
        this.emergencyTrigger = emergencyTrigger;
    }

    // Getters and setters
    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSmartStickId(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public boolean isStartFlag() {
        return startFlag;
    }

    public void setStartFlag(boolean startFlag) {
        this.startFlag = startFlag;
    }
}
