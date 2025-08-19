package kdg.be.pathpilot.dto;

import java.time.LocalDateTime;

public class GpsRequestData {
    private double latitude;
    private double longitude;
    private LocalDateTime time;
    private String serialNumber;
    private boolean start;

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

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSmartStickId(int smartStickId) {
        this.serialNumber = serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public boolean isStart() {
        return start;
    }

    public void setStart(boolean start) {
        this.start = start;
    }
}
