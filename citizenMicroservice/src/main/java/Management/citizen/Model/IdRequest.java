package Management.citizen.Model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "idrequest")
public class IdRequest {
    @Id
    @GeneratedValue
    private long id;
    private String ownerFayda;
    private String requesterFayda;
    public long houseid;
    public RequestStatus status;
    public RequestType type;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
}
