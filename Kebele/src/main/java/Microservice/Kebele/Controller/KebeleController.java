package Microservice.Kebele.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Microservice.Kebele.DTO.Request.BabyBirthCertKebeleRequest;
import Microservice.Kebele.DTO.Request.KebeleIdRequestData;
import Microservice.Kebele.DTO.Request.SelfBirthCertKebeleRequest;
import Microservice.Kebele.DTO.Request.StatusUpdate;
import Microservice.Kebele.DTO.Response.AllRequests;
import Microservice.Kebele.DTO.Response.ServiceResult;
import Microservice.Kebele.Model.KebeleBabyBirthCertRequest;
import Microservice.Kebele.Model.KebeleBirthCertRequest;
import Microservice.Kebele.Model.KebeleIdRequest;
import Microservice.Kebele.Service.KebeleService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/kebele")
@RequiredArgsConstructor
public class KebeleController {
    private final KebeleService kebeleService;

    @PostMapping("/birthCertificate")
    public ResponseEntity<?> getBirthCert(@RequestBody SelfBirthCertKebeleRequest entity) {
        ServiceResult<KebeleBirthCertRequest> birthCertRequest = kebeleService.getBirthCert(entity);

        if (!birthCertRequest.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(birthCertRequest.getMessage());
        }
        return ResponseEntity.ok(birthCertRequest.isSuccess());
    }

    @PostMapping("/childBirthCertificate")
    public ResponseEntity<?> getChildBirthCert(@RequestBody BabyBirthCertKebeleRequest entity) {
        ServiceResult<KebeleBabyBirthCertRequest> birthCertRequest = kebeleService.getChildBirthCert(entity);

        if (!birthCertRequest.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(birthCertRequest.getMessage());
        }
        return ResponseEntity.ok(birthCertRequest.isSuccess());
    }

    @PostMapping("/Id")
    public ResponseEntity<?> getIdService(@RequestBody KebeleIdRequestData entity) {
        ServiceResult<KebeleIdRequest> birthCertRequest = kebeleService.getIdService(entity);

        if (!birthCertRequest.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(birthCertRequest.getMessage());
        }
        return ResponseEntity.ok(birthCertRequest.isSuccess());
    }

    @GetMapping("/requests")
    public ResponseEntity<?> getAllRequests() {
        ServiceResult<AllRequests> birthCertRequest = kebeleService.getAllRequests();

        if (!birthCertRequest.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(birthCertRequest.getMessage());
        }
        return ResponseEntity.ok(birthCertRequest.getData());
    }

    @GetMapping("/requests/id/{reqId}")
    public ResponseEntity<?> getIDRequest(@PathVariable Long reqId) {
        ServiceResult<KebeleIdRequest> birthCertRequest = kebeleService.getIDRequest(reqId);

        if (!birthCertRequest.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(birthCertRequest.getMessage());
        }
        return ResponseEntity.ok(birthCertRequest.getData());
    }

    @GetMapping("/requests/abirth/{reqId}")
    public ResponseEntity<?> getAdultBirthRequest(@PathVariable Long reqId) {
        ServiceResult<KebeleBirthCertRequest> birthCertRequest = kebeleService.getAdultBirthRequest(reqId);

        if (!birthCertRequest.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(birthCertRequest.getMessage());
        }
        return ResponseEntity.ok(birthCertRequest.getData());
    }

    @GetMapping("/requests/cbirth/{reqId}")
    public ResponseEntity<?> getChildBirthRequest(@PathVariable Long reqId) {
        ServiceResult<KebeleBabyBirthCertRequest> birthCertRequest = kebeleService.getChildBirthRequest(reqId);

        if (!birthCertRequest.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(birthCertRequest.getMessage());
        }
        return ResponseEntity.ok(birthCertRequest.getData());
    }

    @PostMapping("/requests/id/{reqId}")
    public ResponseEntity<?> updateIdRequest(@PathVariable Long reqId, @RequestBody StatusUpdate req) {
        ServiceResult<KebeleIdRequest> birthCertRequest = kebeleService.updateIdRequest(reqId, req.getStatus());

        if (!birthCertRequest.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(birthCertRequest.getMessage());
        }
        return ResponseEntity.ok(birthCertRequest.getData());
    }

    @PostMapping("/requests/abirth/{reqId}")
    public ResponseEntity<?> updateAdultBirthRequest(@PathVariable Long reqId, @RequestBody StatusUpdate req) {
        ServiceResult<KebeleBirthCertRequest> birthCertRequest = kebeleService.updateAdultBirthRequest(reqId,
                req.getStatus());

        if (!birthCertRequest.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(birthCertRequest.getMessage());
        }
        return ResponseEntity.ok(birthCertRequest.getData());
    }

    @PostMapping("/requests/cbirth/{reqId}")
    public ResponseEntity<?> updateChildBirthRequest(@PathVariable Long reqId, @RequestBody StatusUpdate req) {
        ServiceResult<KebeleBabyBirthCertRequest> birthCertRequest = kebeleService.updateChildBirthRequest(reqId,
                req.getStatus());

        if (!birthCertRequest.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(birthCertRequest.getMessage());
        }
        return ResponseEntity.ok(birthCertRequest.getData());
    }

}
