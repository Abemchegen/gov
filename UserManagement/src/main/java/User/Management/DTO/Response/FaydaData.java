package User.Management.DTO.Response;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FaydaData {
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
