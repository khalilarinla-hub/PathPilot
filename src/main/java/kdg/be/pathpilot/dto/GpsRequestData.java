package kdg.be.pathpilot.dto;

import java.time.LocalDateTime;

public class GpsRequestData {
    private double latitude;
    private double longitude;
    private LocalDateTime time;
    private int smartStickId;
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

    public int getSmartStickId() {
        return smartStickId;
    }

    public void setSmartStickId(int smartStickId) {
        this.smartStickId = smartStickId;
    }

    public boolean isStart() {
        return start;
    }

    public void setStart(boolean start) {
        this.start = start;
    }
}
