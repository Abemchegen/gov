package Management.citizen.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import Management.citizen.DTO.Request.Appointment;
import Management.citizen.DTO.Request.BabyBirthCertKebeleRequest;
import Management.citizen.DTO.Request.SelfBirthCertKebeleRequest;
import Management.citizen.DTO.Request.UpdateData;
import Management.citizen.DTO.Response.AllRequests;
import Management.citizen.DTO.Response.BabyBirthStatusUpdate;
import Management.citizen.DTO.Response.KebeleIdRequestData;
import Management.citizen.DTO.Response.ServiceResult;
import Management.citizen.Model.IdRequest;
import Management.citizen.Model.RequestStatus;
import Management.citizen.Model.RequestType;
import Management.citizen.Repo.BabyBirthCertRequestRepo;
import Management.citizen.Repo.BirthCertRequestRepo;
import Management.citizen.Repo.HouseRepo;
import Management.citizen.Repo.IdRequestRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import Management.citizen.Model.BirthCertRequest;
import Management.citizen.Model.House;
import Management.citizen.Model.BabyBirthCertRequest;

@Service
@RequiredArgsConstructor
public class RequestService {
    private final IdRequestRepo idRequestRepo;
    private final BirthCertRequestRepo birthCertRequestRepo;
    private final BabyBirthCertRequestRepo babyBirthCertRequestRepo;
    private final KebeleService kebeleService;
    private final HouseRepo houseRepo;

    @Transactional
    public ServiceResult<IdRequest> createIdRequest(String ownerFaydaId, String requesterFayda, House house,
            RequestType type) {

        IdRequest req = new IdRequest();
        req.setOwnerFayda(ownerFaydaId);
        req.setRequesterFayda(requesterFayda);
        req.setHouseid(house.getId());
        req.setStatus(RequestStatus.Pending);
        req.setType(type);
        req.setAppointmentDate(null);
        req.setAppointmentTime(null);
        IdRequest savedRequest = idRequestRepo.save(req);
        return new ServiceResult<>(true, "Request Created", savedRequest);
    }

    @Transactional
    public ServiceResult<IdRequest> updateIdRequestStatus(Long requestid, RequestStatus status) {

        Optional<IdRequest> req = idRequestRepo.findById(requestid);

        if (!req.isPresent()) {
            return new ServiceResult<>(false, "Request not found", null);
        }
        IdRequest request = req.get();
        request.setStatus(status);

        return new ServiceResult<>(true, "Status updated", request);

    }

    public ServiceResult<BirthCertRequest> createBirthCertRequest(SelfBirthCertKebeleRequest req) {

        BirthCertRequest request = new BirthCertRequest();
        request.setAppointmentDate(req.getAppointmentDate());
        request.setAppointmentTime(req.getAppointmentTime());
        request.setBirthCity(req.getBirthCity());
        request.setBirthRegion(req.getBirthRegion());
        request.setBirthSubsity(req.getBirthSubsity());
        request.setFatherFayda(req.getFatherFayda());
        request.setFatherName(req.getFatherName());
        request.setFaydaId(req.getFaydaId());
        request.setMotherFayda(req.getMotherFayda());
        request.setMotherName(req.getMotherName());
        request.setStatus(RequestStatus.Submitted);
        request.setWoreda(req.getWoreda());
        request.setFileUrl(req.getFileUrl());

        BirthCertRequest savedRequest = birthCertRequestRepo.save(request);
        return new ServiceResult<>(true, "Request created", savedRequest);

    }

    public ServiceResult<BabyBirthCertRequest> createBabyBirthCertRequest(BabyBirthCertKebeleRequest req) {
        BabyBirthCertRequest request = new BabyBirthCertRequest();
        request.setAppointmentDate(req.getAppointmentDate());
        request.setAppointmentTime(req.getAppointmentTime());
        request.setBirthCity(req.getBirthCity());
        request.setBirthRegion(req.getBirthRegion());
        request.setBirthSubsity(req.getBirthSubsity());
        request.setFatherFayda(req.getFatherFayda());
        request.setFatherName(req.getFatherName());
        request.setFaydaId(req.getFaydaId());
        request.setMotherFayda(req.getMotherFayda());
        request.setMotherName(req.getMotherName());
        request.setStatus(RequestStatus.Submitted);
        request.setWoreda(req.getWoreda());
        request.setFileUrl(req.getFileUrl());
        request.setPhotoUrl(req.getPhotoUrl());
        request.setBabyFaydaId(req.getBabyFaydaId());

        BabyBirthCertRequest savedRequest = babyBirthCertRequestRepo.save(request);
        return new ServiceResult<>(true, "Request created", savedRequest);

    }

    public ServiceResult<AllRequests> getAllRequest(String faydaID) {
        List<IdRequest> IdReq = idRequestRepo.findAll();
        List<BirthCertRequest> birthCertRequest = birthCertRequestRepo.findAll();
        List<BabyBirthCertRequest> babyBirthCertRequest = babyBirthCertRequestRepo.findAll();
        AllRequests req = new AllRequests(IdReq, babyBirthCertRequest, birthCertRequest);
        return new ServiceResult<>(true, "result", req);
    }

    public ServiceResult<?> getBabyRequest(Long requestId) {

        Optional<BabyBirthCertRequest> opbirthreq = babyBirthCertRequestRepo.findById(requestId);
        if (opbirthreq.isPresent()) {
            return new ServiceResult<>(true, "Request found", opbirthreq.get());
        }

        return new ServiceResult<>(false, "Requst not found", null);
    }

    public ServiceResult<BirthCertRequest> getBirthCertRequest(Long requestId) {

        Optional<BirthCertRequest> opbabyreq = birthCertRequestRepo.findById(requestId);
        if (opbabyreq.isPresent()) {
            return new ServiceResult<>(true, "Request found", opbabyreq.get());
        }

        return new ServiceResult<>(false, "Requst not found", null);
    }

    public ServiceResult<IdRequest> getIdRequest(Long requestId) {
        Optional<IdRequest> opreq = idRequestRepo.findById(requestId);
        if (opreq.isPresent()) {
            return new ServiceResult<>(true, "Request found", opreq.get());
        }
        return new ServiceResult<>(false, "Requst not found", null);
    }

    @Transactional
    public ServiceResult<KebeleIdRequestData> updateAppointment(Long reqId, Appointment app, String token) {
        Optional<IdRequest> opreq = idRequestRepo.findById(reqId);

        if (!opreq.isPresent()) {
            return new ServiceResult<>(false, "Requst not found", null);
        }

        IdRequest req = opreq.get();
        req.setAppointmentDate(app.date);
        req.setAppointmentTime(app.time);

        Optional<House> house = houseRepo.findById(req.houseid);
        if (!house.isPresent()) {
            return new ServiceResult<>(false,
                    "House Does not exist", null);
        }

        KebeleIdRequestData requestData = new KebeleIdRequestData();
        requestData.setHouseId(house.get().getId());
        requestData.setOwnerFaydaId(req.getOwnerFayda());
        requestData.setRequesterFaydaId(req.getRequesterFayda());
        requestData.setStatus("Pending");
        requestData.setType(req.getType().toString());
        requestData.setAppointmentDate(req.getAppointmentDate());
        requestData.setAppointmentTime(req.getAppointmentTime());

        Boolean success = kebeleService.CreateIdRequest(requestData, req.getRequesterFayda(),
                token);

        if (success) {
            return new ServiceResult<>(true,
                    "Here is the kebele request for id", requestData);
        }
        return new ServiceResult<>(false,
                "Request not created", null);

    }

    public IdRequest findIdRequestByFayda(String faydaId) {
        return idRequestRepo.findByRequesterFayda(faydaId);
    }

    public BirthCertRequest findBirthCertRequestbyFayda(String faydaId) {
        return birthCertRequestRepo.findByFaydaId(faydaId);
    }

    public BabyBirthCertRequest findBabyBirthCertRequesterByFayda(String faydaId, String babyfayda) {
        return babyBirthCertRequestRepo.findByFaydaIdAndBabyFaydaId(faydaId, babyfayda);
    }

    @Transactional
    public IdRequest updateIdRequestResult(UpdateData data) {
        IdRequest req = findIdRequestByFayda(data.getRequesterFayda());

        if (req == null) {
            return null;
        }

        req.setStatus(RequestStatus.valueOf(data.getStatus()));
        return req;

    }

    @Transactional
    public BirthCertRequest udpateABirthRequestResult(UpdateData data) {
        BirthCertRequest req = findBirthCertRequestbyFayda(data.getRequesterFayda());

        if (req == null) {
            return null;
        }

        req.setStatus(RequestStatus.valueOf(data.getStatus()));
        return req;
    }

    @Transactional
    public BabyBirthCertRequest updatecBirthRequest(BabyBirthStatusUpdate req) {
        BabyBirthCertRequest request = findBabyBirthCertRequesterByFayda(req.getRequesterFayda(), req.getBabyFayda());

        if (request == null) {
            return null;
        }

        request.setStatus(RequestStatus.valueOf(req.getStatus()));
        return request;
    }

}
