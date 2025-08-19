package kdg.be.pathpilot.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "smart_stick")
public class SmartStick {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false)
    private String serialNumber;

    @OneToOne(mappedBy = "smartStick")
    private CareReceiver careReceiver;

    @OneToMany(mappedBy = "smartStick", cascade = CascadeType.ALL)
    private List<Route> routes;

    @OneToMany(mappedBy = "smartStick", cascade = CascadeType.ALL)
    private List<GpsData> gpsPoints;

    @OneToMany(mappedBy = "smartStick", cascade = CascadeType.ALL)
    private List<Obstacle> obstacles;

    @OneToMany(mappedBy = "smartStick", cascade = CascadeType.ALL)
    private List<EmergencyEvent> emergencyEvents;

    public SmartStick(int id, String serialNumber, CareReceiver careReceiver) {
        this.id = id;
        this.serialNumber = serialNumber;
        this.careReceiver = careReceiver;
    }

    public SmartStick(){

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public CareReceiver getCareReceiver() {
        return careReceiver;
    }

    public void setCareReceiver(CareReceiver careReceiver) {
        this.careReceiver = careReceiver;
    }

    public List<Route> getRoutes() {
        return routes;
    }

    public void setRoutes(List<Route> routes) {
        this.routes = routes;
    }

    public List<GpsData> getGpsPoints() {
        return gpsPoints;
    }

    public void setGpsPoints(List<GpsData> gpsPoints) {
        this.gpsPoints = gpsPoints;
    }

    public List<Obstacle> getObstacles() {
        return obstacles;
    }

    public void setObstacles(List<Obstacle> obstacles) {
        this.obstacles = obstacles;
    }

    public List<EmergencyEvent> getEmergencyEvents() {
        return emergencyEvents;
    }

    public void setEmergencyEvents(List<EmergencyEvent> emergencyEvents) {
        this.emergencyEvents = emergencyEvents;
    }

}
