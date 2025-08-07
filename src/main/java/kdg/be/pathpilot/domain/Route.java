package kdg.be.pathpilot.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "route")
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @ManyToOne
    @JoinColumn( name = "user_id")
    private CareReceiver user;

    @ManyToOne
    @JoinColumn(name = "smart_stick_id")
    private SmartStick smartStick;

    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL)
    private List<GpsData> gpsPoints;

    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL)
    private List<Obstacle> obstacles;

    private boolean isActive = true;

    public Route(){

    }
    public Route(int id, LocalDateTime startTime, LocalDateTime endTime, CareReceiver user, List<GpsData> gpsPoints, List<Obstacle> obstacles) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.user = user;
        this.gpsPoints = gpsPoints;
        this.obstacles = obstacles;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public CareReceiver getUser() {
        return user;
    }

    public void setUser(CareReceiver user) {
        this.user = user;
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

    public SmartStick getSmartStick() {
        return smartStick;
    }

    public void setSmartStick(SmartStick smartStick) {
        this.smartStick = smartStick;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
