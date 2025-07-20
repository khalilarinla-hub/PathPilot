package kdg.be.pathpilot.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "smart_stick")
public class SmartStick {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String serialNumber;

    @OneToOne(mappedBy = "smartStick")
    private CareReceiver careReceiver;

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
}
