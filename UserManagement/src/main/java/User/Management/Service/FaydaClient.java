package User.Management.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import User.Management.DTO.Request.VerifyOtpRequest;
import User.Management.DTO.Response.FaydaData;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FaydaClient {

    private final RestTemplate restTemplate;

    public FaydaData verifyOtp(String faydaId, String otp) {
        System.out.println(faydaId + "faydaaaaaaaaaa");
        String url = "http://fayda-service:8080/fayda/verify/" + faydaId;
        VerifyOtpRequest request = new VerifyOtpRequest(otp);
        return restTemplate.postForObject(url, request, FaydaData.class);

    }

    public String sendOtp(String faydaId) {
        String url = "http://fayda-service:8080/fayda/sendOtp/" + faydaId;
        return restTemplate.postForObject(url, null, String.class);

    }

    public FaydaData getUser(String faydaId) {
        String url = "http://fayda-service:8080/fayda/user/" + faydaId;
        return restTemplate.getForObject(url, FaydaData.class);

    }

}
