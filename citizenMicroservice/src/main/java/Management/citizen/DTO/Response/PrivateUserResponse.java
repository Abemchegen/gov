package Management.citizen.DTO.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PrivateUserResponse {
    public String name;
    public String fatherName;
    public String GrandFatherName;
    public String email;
}
