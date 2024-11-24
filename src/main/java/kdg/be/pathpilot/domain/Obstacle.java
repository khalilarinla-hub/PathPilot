package kdg.be.pathpilot.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Obstacle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;


    private double distance;

    public Obstacle() {

    }

    public Obstacle(double distance) {
        this.distance = distance;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }
}
