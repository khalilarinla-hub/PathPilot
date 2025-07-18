package kdg.be.pathpilot.domain;

import jakarta.persistence.*;

@Entity
@Table( name = "caretaker")
@DiscriminatorValue("CARETAKER")
public class CareTaker extends User{

    private String fullName;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private SmartStick smartStickId;

    @ManyToOne
    @JoinColumn(name = "caregiver_id")
    private CareGiver caregiver;

    public CareTaker() {
    }

    public SmartStick getSmartStickId() {
        return smartStickId;
    }

    public void setSmartStickId(SmartStick smartStickId) {
        this.smartStickId = smartStickId;
    }

    public CareGiver getCaregiver() {
        return caregiver;
    }

    public void setCaregiver(CareGiver caregiver) {
        this.caregiver = caregiver;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
