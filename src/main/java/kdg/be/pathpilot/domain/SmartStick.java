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
    @OneToMany(mappedBy = "smartStickId")
    private List<CareReceiver> careTakers;

    public SmartStick(int id, String serialNumber, User user, List<CareReceiver> careTakers) {
        this.id = id;
        this.serialNumber = serialNumber;
        this.careTakers = careTakers;
    }

    public SmartStick(){

    }
}
