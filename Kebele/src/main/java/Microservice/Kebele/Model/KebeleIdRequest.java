package Microservice.Kebele.Model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "kebeleidrequest")
public class KebeleIdRequest {
    @Id
    @GeneratedValue
    private long id;
    private String ownerFayda;
    private String requesterFayda;
    public Long houseId;
    public RequestStatus status;
    public RequestType type;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
}
