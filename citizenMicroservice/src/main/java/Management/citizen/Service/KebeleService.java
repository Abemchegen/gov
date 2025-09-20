package Management.citizen.Service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import Management.citizen.DTO.Request.BabyBirthCertKebeleRequest;
import Management.citizen.DTO.Request.SelfBirthCertKebeleRequest;
import Management.citizen.DTO.Response.KebeleIdRequestData;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KebeleService {
        private final RestTemplate restTemplate;

        public Boolean CreateBirthCertificateRequest(SelfBirthCertKebeleRequest req, String faydaId,
                        String token) {
                String url = "http://localhost:8083/kebele/birthCertificate";
                HttpHeaders headers = new HttpHeaders();
                headers.set("Authorization", "Bearer " + token);
                HttpEntity<SelfBirthCertKebeleRequest> entity = new HttpEntity<>(req, headers);
                ResponseEntity<Boolean> response = restTemplate.exchange(
                                url, HttpMethod.POST, entity, Boolean.class);
                return response.getBody();
        }

        public Boolean CreateBirthCertificateRequest(BabyBirthCertKebeleRequest req, String faydaId,
                        String token) {
                String url = "http://localhost:8083/kebele/childBirthCertificate";
                HttpHeaders headers = new HttpHeaders();
                headers.set("Authorization", "Bearer " + token);
                HttpEntity<BabyBirthCertKebeleRequest> entity = new HttpEntity<>(req, headers);
                ResponseEntity<Boolean> response = restTemplate.exchange(
                                url, HttpMethod.POST, entity, Boolean.class);
                return response.getBody();
        }

        public Boolean CreateIdRequest(KebeleIdRequestData req, String faydaId,
                        String token) {
                String url = "http://localhost:8083/kebele/Id";
                HttpHeaders headers = new HttpHeaders();
                headers.set("Authorization", "Bearer " + token);
                HttpEntity<KebeleIdRequestData> entity = new HttpEntity<>(req, headers);
                ResponseEntity<Boolean> response = restTemplate.exchange(
                                url, HttpMethod.POST, entity, Boolean.class);
                return response.getBody();
        }
}
