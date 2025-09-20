package Management.citizen.DTO.Response;

import java.util.List;

import Management.citizen.Model.BabyBirthCertRequest;
import Management.citizen.Model.BirthCertRequest;
import Management.citizen.Model.IdRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AllRequests {
    public List<IdRequest> idRequests;
    public List<BabyBirthCertRequest> babyBirthCertificates;
    public List<BirthCertRequest> adultBirthCertificates;

}
