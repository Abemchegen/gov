package User.Management.DTO.Response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
    public String token;
    public String statusDesc;
    public UserResponse user;
}
