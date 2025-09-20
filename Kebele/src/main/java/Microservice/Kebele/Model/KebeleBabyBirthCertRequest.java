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
@Table(name = "kebelebabycertrequest")
public class KebeleBabyBirthCertRequest {
    @Id
    @GeneratedValue
    private long id;
    private String faydaId;
    private String babyFaydaId;
    private String fileUrl;
    private String photoUrl;
    private String motherName;
    private String motherFayda;
    private String fatherName;
    private String fatherFayda;
    private String birthRegion;
    private String birthCity;
    private String birthSubsity;
    private String Woreda;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private RequestStatus status;

}
