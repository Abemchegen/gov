package Management.citizen.DTO.Request;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class UpdateData {
    public String status;
    public String requesterFayda;
    public String requestType;

}
