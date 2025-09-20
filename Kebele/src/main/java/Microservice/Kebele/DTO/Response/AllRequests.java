package Microservice.Kebele.DTO.Response;

import java.util.List;

import Microservice.Kebele.Model.KebeleBabyBirthCertRequest;
import Microservice.Kebele.Model.KebeleBirthCertRequest;
import Microservice.Kebele.Model.KebeleIdRequest;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AllRequests {
    public List<KebeleIdRequest> idRequests;
    public List<KebeleBabyBirthCertRequest> babyBirthCertificates;
    public List<KebeleBirthCertRequest> adultBirthCertificates;

}
