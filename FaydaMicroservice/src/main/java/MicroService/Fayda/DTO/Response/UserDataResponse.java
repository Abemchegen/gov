package MicroService.Fayda.DTO.Response;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserDataResponse {
    private boolean success;
    private String message;
    private String faydaId;
    private String name;
    private String fatherName;
    private String GrandFatherName;
    private String email;
    private LocalDate dateOfBirth;
    private String region;
    private String sex;
    private String phoneNumber;
    private String subCity;
    private String woreda;
    private String pictureUrl;

}
