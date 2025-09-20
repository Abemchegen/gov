package User.Management.Model;

import java.time.LocalDate;
import java.util.Set;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {
    @Id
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
    @ElementCollection(targetClass = Role.class)
    @Enumerated(EnumType.STRING)
    private Set<Role> role;
}
