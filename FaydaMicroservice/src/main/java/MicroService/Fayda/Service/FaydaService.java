package MicroService.Fayda.Service;

import java.security.SecureRandom;
import java.util.Optional;

import org.springframework.stereotype.Service;

import MicroService.Fayda.DTO.Request.VerifyOtpRequest;
import MicroService.Fayda.DTO.Response.ServiceResponse;
import MicroService.Fayda.DTO.Response.UserDataResponse;
import MicroService.Fayda.Model.User;
import MicroService.Fayda.Repo.FaydaRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FaydaService {

    private final FaydaRepo faydaRepo;
    private final EmailService emailService;

    private UserDataResponse mapToResponse(User user) {
        if (user == null)
            return null;
        else {
            return new UserDataResponse(true, "Valid Fayda Id", user.getFaydaId(), user.getName(),
                    user.getFatherName(),
                    user.getGrandFatherName(), user.getEmail(), user.getDateOfBirth(), user.getRegion(), user.getSex(),
                    user.getPhoneNumber(), user.getSubCity(), user.getWoreda(), user.getPictureUrl());
        }
    }

    @Transactional
    public ServiceResponse<String> sendOtp(String faydaid) {
        Optional<User> opuser = faydaRepo.findById(faydaid);
        if (!opuser.isPresent()) {
            return new ServiceResponse<>(false, "User not found", null);

        }
        String code = String.valueOf(100000 + new SecureRandom().nextInt(900000));

        try {
            emailService.sendMessage(opuser.get().getEmail(), "Fayda verification otp code",
                    "Your fayda verification otp is " + code
                            + " . If you haven't requested this code, you can safely ignore it.");
            opuser.get().setOtp(code);
            return new ServiceResponse<>(true, "Otp sent", null);

        } catch (Exception e) {

            return new ServiceResponse<>(false, "Failed to send OTP: " + e.getMessage(), null);
        }

    }

    public ServiceResponse<UserDataResponse> getUser(String faydaid) {
        Optional<User> opuser = faydaRepo.findById(faydaid);
        if (!opuser.isPresent()) {
            return new ServiceResponse<>(false, "User not found", null);

        }
        UserDataResponse res = mapToResponse(opuser.get());
        return new ServiceResponse<>(true, "User found", res);

    }

    @Transactional
    public ServiceResponse<UserDataResponse> verifyOtp(String faydaid, VerifyOtpRequest req) {
        Optional<User> opuser = faydaRepo.findById(faydaid);
        if (!opuser.isPresent()) {
            return new ServiceResponse<>(false, "User not found", null);
        }
        if (opuser.get().getOtp().equals(req.otp())) {
            opuser.get().setOtp(null);
            UserDataResponse res = mapToResponse(opuser.get());
            return new ServiceResponse<>(true, "User found", res);
        } else {
            return new ServiceResponse<>(false, "Otp incorret", null);

        }
    }

}
