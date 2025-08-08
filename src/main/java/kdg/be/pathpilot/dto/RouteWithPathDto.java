package kdg.be.pathpilot.dto;

import java.util.List;

public class RouteWithPathDto {
    private List<double[]> path;
    private int frequency;

    public RouteWithPathDto(List<double[]> path, int frequency) {
        this.path = path;
        this.frequency = frequency;
    }

    public List<double[]> getPath() { return path; }
    public int getFrequency() { return frequency; }
}
