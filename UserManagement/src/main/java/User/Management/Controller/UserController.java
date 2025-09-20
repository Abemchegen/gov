package User.Management.Controller;

import org.springframework.web.bind.annotation.RestController;

import User.Management.DTO.Request.FaydaIdRequest;
import User.Management.DTO.Request.VerifyRequest;
import User.Management.DTO.Response.LoginResponse;
import User.Management.DTO.Response.LoginServiceResponse;
import User.Management.DTO.Response.ServiceResponse;
import User.Management.DTO.Response.UserResponse;
import User.Management.Service.UserService;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/public/login")
    public ResponseEntity<String> login(@RequestBody FaydaIdRequest req) {
        String resp = userService.login(req);
        return ResponseEntity.ok().body(resp);
    }

    @PostMapping("/public/verifyFayda")
    public ResponseEntity<LoginResponse> verifyFayda(@RequestBody VerifyRequest req, HttpServletResponse response) {
        LoginServiceResponse resp = userService.verifyFayda(req);
        String cookie = "refreshToken=" + resp.refreshToken + "; Max-Age=100000; Path=/; HttpOnly; ";
        response.setHeader("Set-Cookie", cookie);
        LoginResponse r = new LoginResponse(resp.token, resp.statusDesc, resp.user);
        return ResponseEntity.ok().body(r);
    }

    @PostMapping("/public/refresh")
    public ResponseEntity<?> refreshToken(HttpServletRequest request,
            HttpServletResponse response) {
        ServiceResponse<LoginServiceResponse> resp = userService.refreshToken(request);
        if (!resp.success) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        LoginServiceResponse data = resp.getData();
        String cookie = "refreshToken=" + data.refreshToken + "; Max-Age=100000; Path=/; HttpOnly; ";
        response.setHeader("Set-Cookie", cookie);
        LoginResponse r = new LoginResponse(data.token, data.statusDesc, data.user);
        return ResponseEntity.ok().body(r);
    }

    @GetMapping("/{faydaid}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String faydaid) {
        UserResponse resp = userService.getUser(faydaid);
        return ResponseEntity.ok().body(resp);
    }

}
