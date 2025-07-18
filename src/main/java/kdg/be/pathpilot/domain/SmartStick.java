package kdg.be.pathpilot.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "smartstick")
public class SmartStick {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String serialNumber;
    @OneToMany(mappedBy = "eBikeModel")
    private List<CareTaker> careTakers;

    public SmartStick(int id, String serialNumber, User user, List<CareTaker> careTakers) {
        this.id = id;
        this.serialNumber = serialNumber;
        this.careTakers = careTakers;
    }
}
