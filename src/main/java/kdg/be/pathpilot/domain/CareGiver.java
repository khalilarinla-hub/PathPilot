package kdg.be.pathpilot.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "caregivers")
public class CareGiver {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String username;
    private String password;
    private String fullname;

    @OneToMany(mappedBy = "caregiver")
    private List<VisuallyImpairedPerson> assistedUsers;

    public CareGiver() {

    }

    public CareGiver(Long id, String username, String password, String fullname) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullname = fullname;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public List<VisuallyImpairedPerson> getAssistedUsers() {
        return assistedUsers;
    }

    public void setAssistedUsers(List<VisuallyImpairedPerson> assistedUsers) {
        this.assistedUsers = assistedUsers;
    }

}
