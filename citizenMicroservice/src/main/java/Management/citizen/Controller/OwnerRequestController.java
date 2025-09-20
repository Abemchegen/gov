package Management.citizen.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Management.citizen.DTO.Response.OwnerRequestData;
import Management.citizen.DTO.Response.ServiceResult;
import Management.citizen.Model.OwnerRequest;
import Management.citizen.Service.OwnerRequestService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/owner")
@RequiredArgsConstructor
public class OwnerRequestController {

    private final OwnerRequestService ownerRequestService;

    @GetMapping("/{ownerid}")
    public ResponseEntity<?> getAllReqests(@PathVariable String ownerFayda,
            @RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");
        ServiceResult<List<OwnerRequestData>> resp = ownerRequestService.getAllReqests(ownerFayda, token);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

    @GetMapping("/request/{requestid}")
    public ResponseEntity<?> getReqest(@PathVariable long requestid,
            @RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");
        ServiceResult<OwnerRequestData> resp = ownerRequestService.getRequest(requestid, token);

        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

    @PutMapping("updateStatus/{requestid}")
    public ResponseEntity<?> updateRequestStatus(@PathVariable long requestid,
            @RequestHeader("Authorization") String authorizationHeader, @RequestBody String status) {
        String token = authorizationHeader.replace("Bearer ", "");
        ServiceResult<OwnerRequest> resp = ownerRequestService.updateRequestStatus(status, requestid, token);

        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

}