package Management.citizen.Repo;

import Management.citizen.DTO.Response.PrivateUserResponse;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HouseResponse {
    public long houseID;
    public PrivateUserResponse owner;
    public String region;
    public String city;
    public String subcity;
}
