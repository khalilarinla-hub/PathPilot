package kdg.be.pathpilot.dto;

import java.time.LocalDateTime;

public class GpsDistanceDto {


    private double latitude;
    private double longitude;
    private LocalDateTime time;
    private int smartStickId;
    private boolean startFlag;
    private double distance;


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

    public int getSmartStickId() {
        return smartStickId;
    }

    public void setSmartStickId(int smartStickId) {
        this.smartStickId = smartStickId;
    }

    public boolean isStartFlag() {
        return startFlag;
    }

    public void setStartFlag(boolean startFlag) {
        this.startFlag = startFlag;
    }
}
