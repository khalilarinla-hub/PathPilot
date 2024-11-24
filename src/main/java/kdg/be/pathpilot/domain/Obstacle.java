package kdg.be.pathpilot.domain;

public class Obstacle {
    private double distance;

    public  Obstacle(){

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
