package Microservice.Kebele.DTO.Response;

import java.time.LocalDate;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    public String faydaId;
    public String name;
    public String fatherName;
    public String GrandFatherName;
    public String email;
    public LocalDate dateOfBirth;
    public String region;
    public String sex;
    public String phoneNumber;
    public String subCity;
    public String woreda;
    public String pictureUrl;
    public Set<String> role;

}
