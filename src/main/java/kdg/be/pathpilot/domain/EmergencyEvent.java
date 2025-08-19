package kdg.be.pathpilot.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "emergency_event")
public class EmergencyEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private LocalDateTime time;

    @Column(nullable = false)
    private boolean active = true;  // true until caregiver acknowledges it

    @ManyToOne
    @JoinColumn(name = "care_receiver_id")
    private CareReceiver careReceiver;

    @ManyToOne
    @JoinColumn(name = "smart_stick_id")
    private SmartStick smartStick;

    @OneToOne
    @JoinColumn(name = "gps_data_id")
    private GpsData gpsData;   // link to exact location/time

    public EmergencyEvent() {
    }





    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public CareReceiver getCareReceiver() {
        return careReceiver;
    }

    public void setCareReceiver(CareReceiver careReceiver) {
        this.careReceiver = careReceiver;
    }

    public SmartStick getSmartStick() {
        return smartStick;
    }

    public void setSmartStick(SmartStick smartStick) {
        this.smartStick = smartStick;
    }

    public GpsData getGpsData() {
        return gpsData;
    }

    public void setGpsData(GpsData gpsData) {
        this.gpsData = gpsData;
    }


}
