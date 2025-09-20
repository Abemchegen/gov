package Management.citizen.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Management.citizen.DTO.Request.Appointment;
import Management.citizen.DTO.Request.FaydaRequest;
import Management.citizen.DTO.Response.AllRequests;
import Management.citizen.DTO.Response.KebeleIdRequestData;
import Management.citizen.DTO.Response.ServiceResult;
import Management.citizen.Service.RequestService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/request")
@RequiredArgsConstructor
public class RequestController {
    private final RequestService requestService;

    @PostMapping("/getAllRequest")
    public ResponseEntity<?> getAllRequest(@RequestBody FaydaRequest req) {
        ServiceResult<AllRequests> resp = requestService.getAllRequest(req.faydaID);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());

    }

    @PostMapping("/getidrequest/{reqId}")
    public ResponseEntity<?> getIdRequest(@PathVariable Long reqId) {
        ServiceResult<?> resp = requestService.getIdRequest(reqId);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());

    }

    @PostMapping("/getBabyBirthRequest/{reqId}")
    public ResponseEntity<?> getBabyBirthRequest(@PathVariable Long reqId) {
        ServiceResult<?> resp = requestService.getBirthCertRequest(reqId);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());

    }

    @PostMapping("/getBirthRequest/{reqId}")
    public ResponseEntity<?> getBirthRequest(@PathVariable Long reqId) {
        ServiceResult<?> resp = requestService.getBabyRequest(reqId);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());

    }

    @PostMapping("/updateRequest/{reqId}")
    public ResponseEntity<?> updateAppointment(@PathVariable Long reqId, @RequestBody Appointment req,
            @RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");
        ServiceResult<KebeleIdRequestData> resp = requestService.updateAppointment(reqId, req, token);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());

    }
}
