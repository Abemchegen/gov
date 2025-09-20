package Management.citizen.DTO.Request;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;

@Data
public class BabyBirthCertificateRequest {
    public String faydaId;
    public String babyFayda;
    private String motherName;
    private String motherFayda;
    private String fatherName;
    private String fatherFayda;
    public String birthRegion;
    public String birthCity;
    public String birthSubsity;
    public String Woreda;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
}
