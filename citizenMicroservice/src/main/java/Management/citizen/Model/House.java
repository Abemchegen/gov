package Management.citizen.Model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "house")
public class House {
    @Id
    @GeneratedValue
    private long id;
    private String region;
    private String city;
    private String subcity;
    @ManyToOne
    @JoinColumn(name = "faydaId")
    private Citizen owner;
    @OneToMany
    @JoinColumn(name = "house_id")
    private List<Citizen> occupants;
    @OneToMany(mappedBy = "house")
    private List<OwnerRequest> request;
}
