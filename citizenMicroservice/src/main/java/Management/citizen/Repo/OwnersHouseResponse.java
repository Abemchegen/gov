package Management.citizen.Repo;

import java.util.List;

import Management.citizen.DTO.Response.UserResponse;
import Management.citizen.Model.OwnerRequest;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OwnersHouseResponse {
    public long houseID;
    public String region;
    public String city;
    public String subcity;
    List<UserResponse> occupants;
    private List<OwnerRequest> request;

}
