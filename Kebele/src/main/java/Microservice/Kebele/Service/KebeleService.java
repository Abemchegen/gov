package Microservice.Kebele.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import Microservice.Kebele.DTO.Request.BabyBirthCertKebeleRequest;
import Microservice.Kebele.DTO.Request.KebeleIdRequestData;
import Microservice.Kebele.DTO.Request.SelfBirthCertKebeleRequest;
import Microservice.Kebele.DTO.Response.AllRequests;
import Microservice.Kebele.DTO.Response.ServiceResult;
import Microservice.Kebele.Model.KebeleBabyBirthCertRequest;
import Microservice.Kebele.Model.KebeleBirthCertRequest;
import Microservice.Kebele.Model.KebeleIdRequest;
import Microservice.Kebele.Model.RequestStatus;
import Microservice.Kebele.Model.RequestType;
import Microservice.Kebele.Repo.BabyBirthCertRequestRepo;
import Microservice.Kebele.Repo.BirthCertRequestRepo;
import Microservice.Kebele.Repo.IdRequestRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KebeleService {

    private final BabyBirthCertRequestRepo babyBirthCertRequestRepo;
    private final BirthCertRequestRepo birthCertRequestRepo;
    private final IdRequestRepo idRequestRepo;

    public ServiceResult<KebeleBirthCertRequest> getBirthCert(SelfBirthCertKebeleRequest req) {

        KebeleBirthCertRequest request = new KebeleBirthCertRequest();
        request.setAppointmentDate(req.getAppointmentDate());
        request.setAppointmentTime(req.getAppointmentTime());
        request.setBirthCity(req.getBirthCity());
        request.setBirthRegion(req.getBirthRegion());
        request.setBirthSubsity(req.getBirthSubsity());
        request.setFatherFayda(req.getFatherFayda());
        request.setFatherName(req.getFatherName());
        request.setFaydaId(req.getFaydaId());
        request.setFileUrl(req.getFileUrl());
        request.setMotherFayda(req.getMotherFayda());
        request.setMotherName(req.getMotherName());
        request.setStatus(RequestStatus.valueOf(req.getStatus()));
        request.setWoreda(req.getWoreda());

        KebeleBirthCertRequest savedRequest = birthCertRequestRepo.save(request);
        return new ServiceResult<>(true, "Request Submitted", savedRequest);

    }

    public ServiceResult<KebeleBabyBirthCertRequest> getChildBirthCert(BabyBirthCertKebeleRequest req) {
        KebeleBabyBirthCertRequest request = new KebeleBabyBirthCertRequest();
        request.setAppointmentDate(req.getAppointmentDate());
        request.setAppointmentTime(req.getAppointmentTime());
        request.setBirthCity(req.getBirthCity());
        request.setBirthRegion(req.getBirthRegion());
        request.setBirthSubsity(req.getBirthSubsity());
        request.setFatherFayda(req.getFatherFayda());
        request.setFatherName(req.getFatherName());
        request.setFaydaId(req.getFaydaId());
        request.setFileUrl(req.getFileUrl());
        request.setMotherFayda(req.getMotherFayda());
        request.setMotherName(req.getMotherName());
        request.setStatus(RequestStatus.valueOf(req.getStatus()));
        request.setWoreda(req.getWoreda());
        request.setFileUrl(req.getFileUrl());
        request.setBabyFaydaId(req.getBabyFaydaId());

        KebeleBabyBirthCertRequest savedRequest = babyBirthCertRequestRepo.save(request);
        return new ServiceResult<>(true, "Request Submitted", savedRequest);

    }

    public ServiceResult<KebeleIdRequest> getIdService(KebeleIdRequestData req) {

        KebeleIdRequest request = new KebeleIdRequest();
        request.setAppointmentDate(req.getAppointmentDate());
        request.setAppointmentTime(req.getAppointmentTime());
        request.setHouseId(req.getHouseId());
        request.setOwnerFayda(req.getOwnerFaydaId());
        request.setRequesterFayda(req.getRequesterFaydaId());
        request.setStatus(RequestStatus.valueOf(req.getStatus()));
        request.setType(RequestType.valueOf(req.getType()));

        KebeleIdRequest savedRequest = idRequestRepo.save(request);
        return new ServiceResult<>(true, "Request Submitted", savedRequest);

    }

    public ServiceResult<AllRequests> getAllRequests() {
        List<KebeleIdRequest> IdReq = idRequestRepo.findAll();
        List<KebeleBirthCertRequest> birthCertRequest = birthCertRequestRepo.findAll();
        List<KebeleBabyBirthCertRequest> babyBirthCertRequest = babyBirthCertRequestRepo.findAll();

        AllRequests req = new AllRequests(IdReq, babyBirthCertRequest, birthCertRequest);
        return new ServiceResult<>(true, "result", req);
    }

    public ServiceResult<KebeleIdRequest> getIDRequest(Long reqId) {
        Optional<KebeleIdRequest> opreq = idRequestRepo.findById(reqId);
        if (opreq.isPresent()) {
            return new ServiceResult<>(true, "Request found", opreq.get());
        }
        return new ServiceResult<>(false, "Requst not found", null);
    }

    public ServiceResult<KebeleBirthCertRequest> getAdultBirthRequest(Long reqId) {

        Optional<KebeleBirthCertRequest> opbabyreq = birthCertRequestRepo.findById(reqId);
        if (opbabyreq.isPresent()) {
            return new ServiceResult<>(true, "Request found", opbabyreq.get());
        }

        return new ServiceResult<>(false, "Requst not found", null);
    }

    public ServiceResult<KebeleBabyBirthCertRequest> getChildBirthRequest(Long reqId) {

        Optional<KebeleBabyBirthCertRequest> opbirthreq = babyBirthCertRequestRepo.findById(reqId);
        if (opbirthreq.isPresent()) {
            return new ServiceResult<>(true, "Request found", opbirthreq.get());
        }

        return new ServiceResult<>(false, "Requst not found", null);
    }

    @Transactional
    public ServiceResult<KebeleIdRequest> updateIdRequest(Long reqId, String status) {
        Optional<KebeleIdRequest> opreq = idRequestRepo.findById(reqId);
        if (!opreq.isPresent()) {
            return new ServiceResult<>(false, "Request not found", null);
        }
        KebeleIdRequest req = opreq.get();
        req.setStatus(RequestStatus.valueOf(status));

        return new ServiceResult<>(true, "Requst updated", req);
    }

    @Transactional
    public ServiceResult<KebeleBirthCertRequest> updateAdultBirthRequest(Long reqId, String status) {
        Optional<KebeleBirthCertRequest> opbabyreq = birthCertRequestRepo.findById(reqId);
        if (!opbabyreq.isPresent()) {
            return new ServiceResult<>(false, "Request not found", null);
        }
        KebeleBirthCertRequest req = opbabyreq.get();
        req.setStatus(RequestStatus.valueOf(status));

        return new ServiceResult<>(true, "Request updated", req);

    }

    @Transactional
    public ServiceResult<KebeleBabyBirthCertRequest> updateChildBirthRequest(Long reqId, String status) {
        Optional<KebeleBabyBirthCertRequest> opbirthreq = babyBirthCertRequestRepo.findById(reqId);
        if (!opbirthreq.isPresent()) {
            return new ServiceResult<>(false, "Request not found", null);
        }
        KebeleBabyBirthCertRequest req = opbirthreq.get();
        req.setStatus(RequestStatus.valueOf(status));

        return new ServiceResult<>(true, "Requst updated", null);
    }

}
