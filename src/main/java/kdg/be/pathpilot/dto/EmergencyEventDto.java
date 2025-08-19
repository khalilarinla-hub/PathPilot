package kdg.be.pathpilot.dto;

import kdg.be.pathpilot.domain.EmergencyEvent;

import java.time.LocalDateTime;

public class EmergencyEventDto {
    private int id;
    private LocalDateTime time;
    private int smartStickId;
    private String careReceiverName;
    private double latitude;
    private double longitude;
    private boolean active;

    // Constructors, getters, setters


    public EmergencyEventDto() {
    }

    public EmergencyEventDto(EmergencyEvent emergency) {
        this.id = emergency.getId();
        this.time = emergency.getTime();
        this.smartStickId = emergency.getSmartStick().getId();
        this.careReceiverName = emergency.getCareReceiver().getName();
        this.latitude = emergency.getGpsData().getLatitude();
        this.longitude = emergency.getGpsData().getLongitude();
        this.active = emergency.isActive();
    }

    // Getters and setters...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDateTime getTime() { return time; }
    public void setTime(LocalDateTime time) { this.time = time; }

    public int getSmartStickId() { return smartStickId; }
    public void setSmartStickId(int smartStickId) { this.smartStickId = smartStickId; }

    public String getCareReceiverName() { return careReceiverName; }
    public void setCareReceiverName(String careReceiverName) { this.careReceiverName = careReceiverName; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}