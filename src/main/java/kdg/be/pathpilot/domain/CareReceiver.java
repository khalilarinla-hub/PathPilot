package kdg.be.pathpilot.domain;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("CARERECEIVER")
public class CareReceiver extends User{

    private String fullName;

    @ManyToOne
    @JoinColumn(name = "productId")
    private SmartStick smartStickId;

    @ManyToOne
    @JoinColumn(name = "caregiver_id")
    private CareGiver caregiver;

    public CareReceiver() {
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
