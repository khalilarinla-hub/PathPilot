package kdg.be.pathpilot.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="care_receiver")
public class CareReceiver {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    private String name;
    private String phone;
    private String address;


    @OneToOne
    @JoinColumn(name = "smart_stick_Id")
    @JsonIgnore
    private SmartStick smartStick;

    @ManyToOne
    @JoinColumn(name = "caregiver_id")
    private CareGiver caregiver;

    @OneToMany(mappedBy = "careReceiver", cascade = CascadeType.ALL)
    private List<EmergencyEvent> emergencyEvents;

    public CareReceiver() {
    }

    public List<EmergencyEvent> getEmergencyEvents() {
        return emergencyEvents;
    }

    public void setEmergencyEvents(List<EmergencyEvent> emergencyEvents) {
        this.emergencyEvents = emergencyEvents;
    }

    public SmartStick getSmartStick() {
        return smartStick;
    }

    public void setSmartStick(SmartStick smartStick) {
        this.smartStick = smartStick;
    }

    public CareGiver getCaregiver() {
        return caregiver;
    }

    public void setCaregiver(CareGiver caregiver) {
        this.caregiver = caregiver;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
