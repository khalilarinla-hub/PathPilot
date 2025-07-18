package kdg.be.pathpilot.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
//@Table(name = "caregiver")
@DiscriminatorValue("CAREGIVER")
public class CareGiver extends User {

    private String phone;
    private String address;

    @OneToMany(mappedBy = "caregiver")
    private List<CareTaker> assistedUsers;

    public CareGiver() {

    }

    public CareGiver(int id, String username, String name, String password, String email,
                     String phone, String address, List<CareTaker> assistedUsers) {
        super(id, username, name, password, email, Roles.CAREGIVER);
        this.phone=phone;
        this.address=address;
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

    public List<CareTaker> getAssistedUsers() {
        return assistedUsers;
    }

    public void setAssistedUsers(List<CareTaker> assistedUsers) {
        this.assistedUsers = assistedUsers;
    }

}
