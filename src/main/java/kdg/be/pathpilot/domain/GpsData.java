package kdg.be.pathpilot.domain;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "gps_data")
public class GpsData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private double latitude;
    private double longitude;
    @Column(name = "time", nullable = false)
    private LocalDateTime time;

    @ManyToOne
    @JoinColumn(name = "care_receiver_id")
    private CareReceiver careReceiver;

    @ManyToOne
    @JoinColumn(name = "route_id")
    private Route route;


    public GpsData(){}



    public GpsData(double latitude, double longitude, LocalDateTime time) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.time =time;
    }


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
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Route getRoute() {
        return route;
    }
    public void setRoute(Route route) {
        this.route = route;
    }

    public CareReceiver getCareReceiver() {
        return careReceiver;
    }

    public void setCareReceiver(CareReceiver receiver) {
        this.careReceiver = receiver;
    }
}
