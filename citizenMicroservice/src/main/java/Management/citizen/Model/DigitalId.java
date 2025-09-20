package Management.citizen.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "digitalid")
public class DigitalId {
    @Id
    @GeneratedValue
    private long id;
    private long houseId;
    private LocalDate expiryDate;
    private String emergencyContact;
    @OneToOne(mappedBy = "digitalId")
    private Citizen citizen;
}
