package User.Management.Service;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import User.Management.Auth.JwtUtil;
import User.Management.DTO.Request.FaydaIdRequest;
import User.Management.DTO.Request.VerifyRequest;
import User.Management.DTO.Response.FaydaData;
import User.Management.DTO.Response.LoginServiceResponse;
import User.Management.DTO.Response.ServiceResponse;
import User.Management.DTO.Response.UserResponse;
import User.Management.Repo.UserRepo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import User.Management.Model.Role;
import User.Management.Model.User;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;
    private final JwtUtil jwUtil;
    private final FaydaClient faydaClient;

    private User converter(FaydaData data, Set<Role> roles) {
        if (data == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Fayda data not found");
        }

        return new User(data.getFaydaId(), data.getName(), data.getFatherName(),
                data.getGrandFatherName(), data.getEmail(),
                data.getDateOfBirth(), data.getRegion(), data.getSex(),
                data.getPhoneNumber(), data.getSubCity(), data.getWoreda(),
                data.getPictureUrl(), roles);
    }

    private FaydaData reverseConverter(User user) {
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        return new FaydaData(user.getFaydaId(), user.getName(), user.getFatherName(),
                user.getGrandFatherName(), user.getEmail(),
                user.getDateOfBirth(), user.getRegion(), user.getSex(),
                user.getPhoneNumber(), user.getSubCity(), user.getWoreda(),
                user.getPictureUrl());
    }

    private UserResponse userResponse(FaydaData data, Set<String> roles) {
        if (data == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Fayda data not found");
        }

        return new UserResponse(data.getFaydaId(), data.getName(), data.getFatherName(),
                data.getGrandFatherName(), data.getEmail(),
                data.getDateOfBirth(), data.getRegion(), data.getSex(),
                data.getPhoneNumber(), data.getSubCity(), data.getWoreda(),
                data.getPictureUrl(), roles);
    }

    private UserResponse userResponseFromUser(User user) {
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        Set<String> roleStrings = user.getRole().stream()
                .map(Enum::name)
                .collect(Collectors.toSet());

        return new UserResponse(user.getFaydaId(), user.getName(), user.getFatherName(),
                user.getGrandFatherName(), user.getEmail(),
                user.getDateOfBirth(), user.getRegion(), user.getSex(),
                user.getPhoneNumber(), user.getSubCity(), user.getWoreda(),
                user.getPictureUrl(), roleStrings);
    }

    public String login(FaydaIdRequest req) {
        return faydaClient.sendOtp(req.faydaId);
    }

    @Transactional
    public LoginServiceResponse verifyFayda(VerifyRequest req) {
        FaydaData res = faydaClient.verifyOtp(req.faydaid(), req.otp());

        Optional<User> opuser = userRepo.findById(res.getFaydaId());
        User user = null;
        if (!opuser.isPresent()) {
            user = converter(res, Set.of(Role.CITIZEN));
            userRepo.save(user);
        } else {
            user = opuser.get();
        }
        UserResponse userres = userResponse(res, Set.of(user.getRole().toString()));

        String token = jwUtil.generateToken(user, false);
        String refreshtoken = jwUtil.generateToken(user, true);
        return new LoginServiceResponse(token, refreshtoken, "Verification Successful", userres);
    }

    @Transactional
    public UserResponse getUser(String faydaid) {

        Optional<User> opuser = userRepo.findById(faydaid);
        if (!opuser.isPresent()) {
            FaydaData res = faydaClient.getUser(faydaid);
            User user = converter(res, Set.of(Role.CITIZEN));
            userRepo.save(user);
            return userResponse(res, Set.of(user.getRole().toString()));
        } else {
            User user = opuser.get();
            return userResponse(reverseConverter(user), Set.of(user.getRole().toString()));
        }
    }

    public ServiceResponse<LoginServiceResponse> refreshToken(HttpServletRequest request) {

        String faydaId = jwUtil.getClaimFromCookie(request);
        if (faydaId == null) {
            return new ServiceResponse<>(false, "user is not found in the system", null);
        }
        Optional<User> opuser = userRepo.findById(faydaId);
        if (!opuser.isPresent()) {
            return new ServiceResponse<>(false, "user is not found in the system", null);
        }
        User user = opuser.get();

        String token = jwUtil.generateToken(user, false);
        String refreshToken = jwUtil.generateToken(user, true);
        UserResponse res = userResponseFromUser(user);
        LoginServiceResponse data = new LoginServiceResponse(token, refreshToken, "Success", res);

        return new ServiceResponse<>(true, "success", data);
    }

}
