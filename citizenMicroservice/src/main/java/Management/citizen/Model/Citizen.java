package Management.citizen.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "citizen")
public class Citizen {

    @Id
    private String faydaId;
    private boolean maritialStatus;

    // Houses
    @OneToMany(mappedBy = "owner")
    private List<House> houses = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "house_id")
    private House house;

    // Certificates
    @OneToOne
    @JoinColumn(name = "birth_certificate_id")
    private BirthCertificate birthCertificate;

    @OneToOne
    @JoinColumn(name = "digitalId_id")
    private DigitalId digitalId;

    // children
    @OneToMany(mappedBy = "mother")
    private List<BirthCertificate> childrenBirthCertificatesAsMother = new ArrayList<>();

    @OneToMany(mappedBy = "father")
    private List<BirthCertificate> childrenBirthCertificatesAsFather = new ArrayList<>();

    public List<Citizen> getChildren() {
        List<Citizen> children = new ArrayList<>();
        children.addAll(
                childrenBirthCertificatesAsMother.stream()
                        .map(BirthCertificate::getCitizen)
                        .collect(Collectors.toList()));
        children.addAll(
                childrenBirthCertificatesAsFather.stream()
                        .map(BirthCertificate::getCitizen)
                        .collect(Collectors.toList()));
        return children;
    }

    public void addChild(BirthCertificate bc, boolean isMother) {
        if (isMother) {
            bc.setMother(this); // update the owning side
            if (!childrenBirthCertificatesAsMother.contains(bc)) {
                childrenBirthCertificatesAsMother.add(bc); // update inverse side in memory
            }
        } else {
            bc.setFather(this);
            if (!childrenBirthCertificatesAsFather.contains(bc)) {
                childrenBirthCertificatesAsFather.add(bc);
            }
        }
    }

}
