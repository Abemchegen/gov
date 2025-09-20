package Management.citizen.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import Management.citizen.DTO.Response.OwnerRequestData;
import Management.citizen.DTO.Response.ServiceResult;
import Management.citizen.DTO.Response.UserResponse;
import Management.citizen.Model.House;
import Management.citizen.Model.OwnerRequest;
import Management.citizen.Model.RequestStatus;
import Management.citizen.Model.RequestType;
import Management.citizen.Repo.OwnerRequestRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OwnerRequestService {
    private final OwnerRequestRepo ownerRequestRepo;
    private final UserService userService;
    private final RequestService requestService;

    private OwnerRequestData converter(OwnerRequest req, UserResponse owner, UserResponse requester) {
        if (req == null || owner == null || requester == null) {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "cannot do the converting from owner request to dto");
        }
        return new OwnerRequestData(req.getId(), owner, requester, req.getHouse().getRegion(), req.getHouse().getCity(),
                req.getHouse().getSubcity(), req.getStatus().toString(), req.getType().toString());
    }

    @Transactional
    public OwnerRequest createRequest(String ownerFaydaId, String requesterFayda, House house,
            RequestType type, Long requestId) {
        OwnerRequest res = new OwnerRequest();
        res.setHouse(house);
        res.setOwnerFayda(ownerFaydaId);
        res.setRequesterFayda(requesterFayda);
        res.setStatus(RequestStatus.Pending);
        res.setType(type);
        res.setRequestID(requestId);
        ownerRequestRepo.save(res);
        return res;
    }

    public ServiceResult<List<OwnerRequestData>> getAllReqests(String ownerFayda, String token) {
        List<OwnerRequest> req = ownerRequestRepo.findByOwnerFayda(ownerFayda);
        List<OwnerRequestData> response = new ArrayList<>();
        for (OwnerRequest r : req) {
            UserResponse owner = userService.getUser(r.getOwnerFayda(), token);
            UserResponse requester = userService.getUser(r.getRequesterFayda(), token);
            OwnerRequestData data = converter(r, owner, requester);
            response.add(data);
        }
        return new ServiceResult<>(true,
                "Here are all the requests", response);
    }

    public ServiceResult<OwnerRequestData> getRequest(long requestid, String token) {

        Optional<OwnerRequest> opreq = ownerRequestRepo.findById(requestid);
        if (!opreq.isPresent()) {
            return new ServiceResult<>(false, "Request not found", null);

        }
        UserResponse owner = userService.getUser(opreq.get().getOwnerFayda(), token);
        UserResponse requester = userService.getUser(opreq.get().getRequesterFayda(), token);
        OwnerRequestData data = converter(opreq.get(), owner, requester);

        return new ServiceResult<>(true,
                "Here is the request", data);
    }

    @Transactional
    public ServiceResult<OwnerRequest> updateRequestStatus(String status, long requestid, String token) {
        Optional<OwnerRequest> opreq = ownerRequestRepo.findById(requestid);
        if (!opreq.isPresent()) {
            return new ServiceResult<>(false, "Request not found", null);
        }
        OwnerRequest req = opreq.get();
        req.setStatus(RequestStatus.valueOf(status));
        requestService.updateIdRequestStatus(req.getRequestID(), req.getStatus());
        return new ServiceResult<>(true, "request status updated", req);

    }
}
