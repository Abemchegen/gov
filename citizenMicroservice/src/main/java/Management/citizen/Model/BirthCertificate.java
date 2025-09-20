package Management.citizen.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "birthcertificate")
public class BirthCertificate {
    @Id
    @GeneratedValue
    private long id;
    private String photoUrl;
    @OneToOne
    private Citizen mother;
    @OneToOne
    private Citizen father;
    private String birthRegion;
    private String birthCity;
    private String birthSubsity;
    private String Woreda;
    @OneToOne(mappedBy = "birthCertificate")
    private Citizen citizen;
}
