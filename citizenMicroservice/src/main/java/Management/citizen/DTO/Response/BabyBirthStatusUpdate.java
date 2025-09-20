package Management.citizen.DTO.Response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BabyBirthStatusUpdate {
    public String status;
    public String requesterFayda;
    public String babyFayda;
    public String requestType;
}
