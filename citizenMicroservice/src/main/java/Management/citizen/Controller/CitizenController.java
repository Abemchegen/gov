package Management.citizen.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import Management.citizen.DTO.Request.BabyBirthCertificateRequest;
import Management.citizen.DTO.Request.FaydaRequest;
import Management.citizen.DTO.Request.NewIdRequest;
import Management.citizen.DTO.Request.SelfBirthCertificateRequest;
import Management.citizen.DTO.Request.UpdateData;
import Management.citizen.DTO.Response.BabyBirthStatusUpdate;
import Management.citizen.DTO.Response.ServiceResult;
import Management.citizen.Model.BabyBirthCertRequest;
import Management.citizen.Model.BirthCertRequest;
import Management.citizen.Model.IdRequest;
import Management.citizen.Repo.HouseResponse;
import Management.citizen.Repo.OwnersHouseResponse;
import Management.citizen.Service.CitizenService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/citizen")
@RequiredArgsConstructor
public class CitizenController {

    private final CitizenService citizenService;

    @PostMapping("/getNewId")
    public ResponseEntity<?> newID(@RequestBody NewIdRequest req,
            @RequestHeader("Authorization") String authorizationHeader) {

        String token = authorizationHeader.replace("Bearer ", "");
        ServiceResult<IdRequest> resp = citizenService.newID(req.houseid, req.faydaID, token);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

    @PostMapping("/renewId")
    public ResponseEntity<?> renewID(@RequestBody FaydaRequest req,
            @RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");

        ServiceResult<IdRequest> resp = citizenService.renewID(req.faydaID, token);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());

    }

    @PostMapping("/changeHouse")
    public ResponseEntity<?> changeHouse(@RequestBody NewIdRequest req,
            @RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");
        ServiceResult<IdRequest> resp = citizenService.changeHouse(req.faydaID, req.houseid, token);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

    @GetMapping("/getAllHouse")
    public ResponseEntity<?> getAllHouse(
            @RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");

        ServiceResult<List<HouseResponse>> resp = citizenService.getAllHouse(token);

        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

    @GetMapping("/getAHouse/{houseid}")
    public ResponseEntity<?> getAHouse(@PathVariable long houseid,
            @RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");

        ServiceResult<HouseResponse> resp = citizenService.getAHouse(houseid, token);

        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

    @GetMapping("/getHouseOwner")
    public ResponseEntity<?> getAllOwnerHouse(@RequestBody FaydaRequest req,
            @RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");

        ServiceResult<List<OwnersHouseResponse>> resp = citizenService.getOwnerHouse(req.faydaID, token);

        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

    @GetMapping("/getAHouseOwner/{houseid}")
    public ResponseEntity<?> getAOwnerHouse(@RequestBody FaydaRequest req, @PathVariable long houseid,
            @RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");

        ServiceResult<OwnersHouseResponse> resp = citizenService.getAOwnerHouse(req.faydaID, houseid, token);

        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

    @PostMapping("/getBirthCertificate")
    public ResponseEntity<?> myBirthCertificate(
            @RequestPart("pdf") MultipartFile pdfFile,
            @RequestPart("request") SelfBirthCertificateRequest req,
            @RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");

        ServiceResult<BirthCertRequest> resp = citizenService.selfBirthCertificate(pdfFile, req, token);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

    @PostMapping("/getChildBirthCertificate")
    public ResponseEntity<?> childBirthCertificate(
            @RequestPart("pdf") MultipartFile pdfFile,
            @RequestPart("image") MultipartFile babypic,
            @RequestPart("request") BabyBirthCertificateRequest req,
            @RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");

        ServiceResult<BabyBirthCertRequest> resp = citizenService.childsBirthCertificate(pdfFile, req, babypic,
                token);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

    @PostMapping("/updateIdRequest")
    public ResponseEntity<?> updateIdRequest(@RequestBody UpdateData data) {

        ServiceResult<IdRequest> resp = citizenService.updateIdRequest(data);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());

    }

    @PostMapping("/updateabirthRequest")
    public ResponseEntity<?> updateAbirthRequest(@RequestBody UpdateData data) {

        ServiceResult<BirthCertRequest> resp = citizenService.updateAbirthRequest(data);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());
    }

    @PostMapping("/updatecbirthRequest")
    public ResponseEntity<?> updatecbirthRequest(@RequestBody BabyBirthStatusUpdate data) {

        ServiceResult<BabyBirthCertRequest> resp = citizenService.updatecbirthRequest(data);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());

    }
}
