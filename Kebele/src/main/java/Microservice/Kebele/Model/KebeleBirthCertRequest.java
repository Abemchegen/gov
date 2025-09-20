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
@Table(name = "kebelebirthcertrequest")
public class KebeleBirthCertRequest {
    @Id
    @GeneratedValue
    private long id;
    private String faydaId;
    private String fileUrl;
    private String motherName;
    private String motherFayda;
    private String fatherName;
    private String fatherFayda;
    private String birthRegion;
    private String birthCity;
    private String birthSubsity;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String Woreda;
    private RequestStatus status;

}
