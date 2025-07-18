package kdg.be.pathpilot.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    private String name;

    public Admin(int id, String username, String name, String password, String email) {
        super(id, username, name, password, email, Roles.ADMIN);
        this.name = name;
    }

    public Admin() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}