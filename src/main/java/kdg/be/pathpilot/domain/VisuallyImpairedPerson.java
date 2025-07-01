package kdg.be.pathpilot.domain;

import jakarta.persistence.*;

@Entity
@Table( name = "visually_impaired_users")
public class VisuallyImpairedPerson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(name = "product_id", nullable = false, unique = true)
    private String deviceId;

    @ManyToOne
    @JoinColumn(name = "caregiver_id")
    private CareGiver caregiver;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
