package kdg.be.pathpilot.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "routes")
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @ManyToOne
    @JoinColumn( name = "user_id")
    private VisuallyImpairedPerson user;

    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL)
    private List<GpsData> gpsPoints;

    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL)
    private List<Obstacle> obstacles;
}
