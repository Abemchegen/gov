package MicroService.Fayda.Controller;

import org.springframework.web.bind.annotation.RestController;

import MicroService.Fayda.DTO.Request.VerifyOtpRequest;
import MicroService.Fayda.DTO.Response.ServiceResponse;
import MicroService.Fayda.DTO.Response.UserDataResponse;
import MicroService.Fayda.Service.FaydaService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/fayda")
@RequiredArgsConstructor
public class FaydaController {

    private final FaydaService faydaService;

    @PostMapping("/sendOtp/{faydaid}")
    public ResponseEntity<String> sendOtp(@PathVariable String faydaid) {
        faydaService.sendOtp(faydaid);
        return ResponseEntity.ok().body("Otp Sent");
    }

    @PostMapping("/verify/{faydaid}")
    public ResponseEntity<?> verifyOtp(@PathVariable String faydaid, @RequestBody VerifyOtpRequest req) {
        ServiceResponse<UserDataResponse> res = faydaService.verifyOtp(faydaid, req);
        if (!res.isSuccess()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(res.getMessage());
        }
        return ResponseEntity.ok().body(res.getData());
    }

    @GetMapping("/user/{faydaid}")
    public ResponseEntity<?> getUser(@PathVariable String faydaid) {
        ServiceResponse<UserDataResponse> res = faydaService.getUser(faydaid);
        if (!res.isSuccess()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(res.getMessage());
        }
        return ResponseEntity.ok().body(res.getData());
    }

}
