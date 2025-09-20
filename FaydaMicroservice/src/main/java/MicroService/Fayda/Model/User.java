package MicroService.Fayda.Model;

import java.time.LocalDate;

import org.springframework.lang.NonNull;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "fayda")
public class User {
    @Id
    private String faydaId;
    @NonNull
    private String name;
    @NonNull
    private String fatherName;
    @NonNull
    private String GrandFatherName;
    @NonNull
    private String email;
    @NonNull
    private LocalDate dateOfBirth;
    @NonNull
    private String region;
    @NonNull
    private String sex;
    @NonNull
    private String phoneNumber;
    @NonNull
    private String subCity;
    @NonNull
    private String woreda;
    @NonNull
    private String pictureUrl;
    private String otp;

}
