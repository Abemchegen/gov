package User.Management.DTO.Response;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class LoginServiceResponse {
    public String token;
    public String refreshToken;
    public String statusDesc;
    public UserResponse user;
}
