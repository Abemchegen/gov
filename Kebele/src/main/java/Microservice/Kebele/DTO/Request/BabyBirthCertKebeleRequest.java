package Microservice.Kebele.DTO.Request;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BabyBirthCertKebeleRequest {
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
    private String status;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
}
