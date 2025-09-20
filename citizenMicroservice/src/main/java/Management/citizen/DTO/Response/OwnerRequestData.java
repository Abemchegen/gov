package Management.citizen.DTO.Response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OwnerRequestData {
    public long id;
    public UserResponse ownerData;
    public UserResponse requesterData;
    public String houseregion;
    public String housecity;
    public String housesubcity;
    public String status;
    public String type;
}
