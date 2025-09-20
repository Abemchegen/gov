package Management.citizen.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import Management.citizen.DTO.Request.BabyBirthCertKebeleRequest;
import Management.citizen.DTO.Request.BabyBirthCertificateRequest;
import Management.citizen.DTO.Request.SelfBirthCertKebeleRequest;
import Management.citizen.DTO.Request.SelfBirthCertificateRequest;
import Management.citizen.DTO.Request.UpdateData;
import Management.citizen.DTO.Response.BabyBirthStatusUpdate;
import Management.citizen.DTO.Response.PrivateUserResponse;
import Management.citizen.DTO.Response.ServiceResult;
import Management.citizen.DTO.Response.UserResponse;
import Management.citizen.Model.BabyBirthCertRequest;
import Management.citizen.Model.BirthCertRequest;
import Management.citizen.Model.Citizen;
import Management.citizen.Model.DigitalId;
import Management.citizen.Model.House;
import Management.citizen.Model.IdRequest;
import Management.citizen.Model.RequestType;
import Management.citizen.Repo.CitizenRepo;
import Management.citizen.Repo.HouseRepo;
import Management.citizen.Repo.HouseResponse;
import Management.citizen.Repo.OwnersHouseResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CitizenService {

    private final CitizenRepo citizenRepo;
    private final HouseRepo houseRepo;
    private final EmailService emailService;
    private final OwnerRequestService ownerRequestService;
    private final UserService userService;
    private final KebeleService kebeleService;
    private final RequestService requestService;
    private final CloudinaryService cloudinaryService;

    @Transactional
    public ServiceResult<IdRequest> newID(long houseID, String faydaId, String token) {
        Optional<Citizen> opcitizen = citizenRepo.findById(faydaId);

        if (!opcitizen.isPresent()) {
            return new ServiceResult<>(false, "Citizen not found", null);
        }

        Citizen citizen = opcitizen.get();
        if (citizen.getBirthCertificate() == null) {
            return new ServiceResult<>(false, "You can not request an id until you get a birth cirtificate", null);
        }

        boolean hasMadeIdRequest = requestService.findIdRequestByFayda(citizen.getFaydaId()) != null;
        if (hasMadeIdRequest) {
            return new ServiceResult<>(false, "You have already submitted an Id request", null);
        }

        UserResponse requesterData = userService.getUser(faydaId, token);

        if (requesterData.getDateOfBirth().plusYears(18).isAfter(LocalDate.now())) {
            return new ServiceResult<>(false, "You can not request an id until you are 18", null);
        }

        Optional<House> opHouse = houseRepo.findById(houseID);
        House house = opHouse.get();

        if (!opHouse.isPresent()) {
            return new ServiceResult<>(false, "House not found", null);
        }

        UserResponse ownerData = userService.getUser(house.getOwner().getFaydaId(), token);

        emailService.sendMessage(ownerData.getEmail(),
                "A request was sent wito your property regarding identification",
                "A person named " + requesterData.getName()
                        + " " + requesterData.getFatherName() + " "
                        + requesterData.getGrandFatherName()
                        + " has request for an identification to be issued to them with your property located at "
                        + house.getRegion() + " /" + house.getCity() + " /" + house.getSubcity()
                        + " . Please log in to the citizen portal to review additional information and approve this request.");
        ServiceResult<IdRequest> idreq = requestService.createIdRequest(faydaId, requesterData.getFaydaId(), house,
                RequestType.New);

        ownerRequestService.createRequest(faydaId, requesterData.getFaydaId(), house,
                RequestType.New, idreq.getData().getId());

        return idreq;
    }

    @Transactional
    public ServiceResult<IdRequest> renewID(String faydaId, String token) {
        Optional<Citizen> opcitizen = citizenRepo.findById(faydaId);

        if (!opcitizen.isPresent()) {
            return new ServiceResult<>(false, "Citizen not found", null);
        }

        Citizen citizen = opcitizen.get();

        if (citizen.getDigitalId() == null) {
            return new ServiceResult<>(false, "You can not request renewal of id until you already have an id", null);
        }

        if (!citizen.getDigitalId().getExpiryDate().isBefore(LocalDate.now())) {
            return new ServiceResult<>(false, "You can not renew an id that's not expired", null);
        }

        boolean hasMadeIdRequest = requestService.findIdRequestByFayda(citizen.getFaydaId()) != null;
        if (hasMadeIdRequest) {
            return new ServiceResult<>(false, "You have already submitted an Id request", null);
        }

        Optional<House> opHouse = houseRepo.findById(citizen.getDigitalId().getHouseId());
        House house = opHouse.get();

        if (!opHouse.isPresent()) {
            return new ServiceResult<>(false, "House not found", null);
        }

        UserResponse ownerData = userService.getUser(house.getOwner().getFaydaId(), token);
        UserResponse requesterData = userService.getUser(faydaId, token);

        emailService.sendMessage(ownerData.getEmail(),
                "A request was sent wito your property regarding identification",
                "A person named " + requesterData.getName()
                        + " " + requesterData.getFatherName() + " "
                        + requesterData.getGrandFatherName()
                        + " has request for an identification to be renewed to them with your property located at "
                        + house.getRegion() + " /" + house.getCity() + " /" + house.getSubcity()
                        + " . Please log in to the citizen portal to review additional information and approve this request.");

        ServiceResult<IdRequest> idreq = requestService.createIdRequest(faydaId, requesterData.getFaydaId(), house,
                RequestType.New);

        ownerRequestService.createRequest(faydaId, requesterData.getFaydaId(), house,
                RequestType.Renew, idreq.getData().getId());

        return idreq;

    }

    @Transactional
    public ServiceResult<IdRequest> changeHouse(String faydaId, long houseId, String token) {
        Optional<Citizen> opcitizen = citizenRepo.findById(faydaId);

        if (!opcitizen.isPresent()) {
            return new ServiceResult<>(false, "Citizen not found", null);
        }

        Citizen citizen = opcitizen.get();

        if (citizen.getDigitalId() == null) {
            return new ServiceResult<>(false, "You can not request change of woreda until you already have an id.",
                    null);

        }

        boolean hasMadeIdRequest = requestService.findIdRequestByFayda(citizen.getFaydaId()) != null;
        if (hasMadeIdRequest) {
            return new ServiceResult<>(false, "You have already submitted an Id request", null);
        }

        Optional<House> opHouse = houseRepo.findById(houseId);
        House house = opHouse.get();

        if (!opHouse.isPresent()) {
            return new ServiceResult<>(false, "House not found", null);
        }

        UserResponse ownerData = userService.getUser(house.getOwner().getFaydaId(), token);
        UserResponse requesterData = userService.getUser(faydaId, token);

        emailService.sendMessage(ownerData.getEmail(),
                "A request was sent wito your property regarding identification",
                "A person named " + requesterData.getName()
                        + " " + requesterData.getFatherName() + " "
                        + requesterData.getGrandFatherName()
                        + " has request for their identification to be transferred to your property located at "
                        + house.getRegion() + " /" + house.getCity() + " /" + house.getSubcity()
                        + " . Please log in to the citizen portal to review additional information and approve this request.");

        ServiceResult<IdRequest> idreq = requestService.createIdRequest(faydaId, requesterData.getFaydaId(), house,
                RequestType.New);
        ownerRequestService.createRequest(faydaId, requesterData.getFaydaId(), house,
                RequestType.Transfer, idreq.getData().getId());

        return idreq;
    }

    @Transactional
    public ServiceResult<BirthCertRequest> selfBirthCertificate(MultipartFile hospitalCertificate,
            SelfBirthCertificateRequest req, String token) {
        Optional<Citizen> opcitizen = citizenRepo.findById(req.faydaId);

        if (!opcitizen.isPresent()) {
            return new ServiceResult<>(false, "Citizen not found", null);
        }
        Citizen citizen = opcitizen.get();

        if (citizen.getBirthCertificate() != null) {
            return new ServiceResult<>(false, "You can not request a birth certifiate when you have one already.",
                    null);
        }
        boolean hasMadeBirthCertRequest = requestService.findBirthCertRequestbyFayda(citizen.getFaydaId()) != null;
        System.out.println(hasMadeBirthCertRequest);
        if (hasMadeBirthCertRequest) {
            System.out.println("dfkhj" + hasMadeBirthCertRequest);
            return new ServiceResult<>(false, "You have already submitted a birth certificate request", null);
        }

        UserResponse res = userService.getUser(citizen.getFaydaId(), token);

        if (res.getDateOfBirth().plusYears(18).isAfter(LocalDate.now())) {
            return new ServiceResult<>(false,
                    "You can not request a birth ceritificate for yourself until you are 18. Have your parent's request it for you.",
                    null);
        }

        String pfp;
        try {
            pfp = cloudinaryService.uploadFile(hospitalCertificate, false);
        } catch (IOException e) {
            return new ServiceResult<>(false,
                    "There was an error uploading the file.",
                    null);
        }

        SelfBirthCertKebeleRequest request = new SelfBirthCertKebeleRequest();
        request.setFaydaId(req.getFaydaId());
        request.setBirthCity(req.getBirthCity());
        request.setBirthRegion(req.getBirthRegion());
        request.setBirthSubsity(req.getBirthSubsity());
        request.setMotherName(req.getMotherName());
        request.setFatherName(req.getFatherName());
        request.setFatherFayda(req.getFatherFayda());
        request.setMotherFayda(req.getMotherFayda());
        request.setWoreda(req.getWoreda());
        request.setFileUrl(pfp);
        request.setStatus("Pending");
        request.setAppointmentDate(req.getAppointmentDate());
        request.setAppointmentTime(req.getAppointmentTime());

        Boolean success = kebeleService.CreateBirthCertificateRequest(request, req.faydaId, token);
        if (success) {
            return requestService.createBirthCertRequest(request);
        } else {
            return new ServiceResult<>(false, "request was not created", null);

        }

    }

    @Transactional
    public ServiceResult<BabyBirthCertRequest> childsBirthCertificate(MultipartFile hospitalCertificate,
            BabyBirthCertificateRequest req, MultipartFile babypic, String token) {
        Optional<Citizen> opcitizen = citizenRepo.findById(req.faydaId);

        if (!opcitizen.isPresent()) {
            return new ServiceResult<>(false, "Citizen not found", null);
        }
        Citizen citizen = opcitizen.get();

        List<Citizen> children = citizen.getChildren();

        if (children.stream().anyMatch(c -> c.getFaydaId().equals(req.getBabyFayda()))) {
            return new ServiceResult<>(false,
                    "You can not request a birth certifiate for you baby when the baby has one already.",
                    null);
        }
        boolean hasMadeBabyBirthCertRequest = requestService
                .findBabyBirthCertRequesterByFayda(citizen.getFaydaId(), req.babyFayda) != null;

        if (hasMadeBabyBirthCertRequest) {
            return new ServiceResult<>(false, "You have already submitted a birth certificate request for this child",
                    null);
        }
        String fileurl;
        try {
            fileurl = cloudinaryService.uploadFile(hospitalCertificate, false);
        } catch (IOException e) {
            return new ServiceResult<>(false,
                    "There was an error uploading the file.",
                    null);
        }
        String pfurlp;
        try {
            pfurlp = cloudinaryService.uploadFile(babypic, true);
        } catch (IOException e) {
            return new ServiceResult<>(false,
                    "There was an error uploading the file.",
                    null);
        }

        BabyBirthCertKebeleRequest request = new BabyBirthCertKebeleRequest();
        request.setFaydaId(req.getFaydaId());
        request.setBabyFaydaId(req.getBabyFayda());
        request.setBirthCity(req.getBirthCity());
        request.setBirthRegion(req.getBirthRegion());
        request.setBirthSubsity(req.getBirthSubsity());
        request.setMotherName(req.getMotherName());
        request.setFatherName(req.getFatherName());
        request.setMotherFayda(req.getMotherFayda());
        request.setFatherFayda(req.getFatherFayda());
        request.setWoreda(req.getWoreda());
        request.setFileUrl(fileurl);
        request.setPhotoUrl(pfurlp);
        request.setStatus("Pending");
        request.setAppointmentDate(req.getAppointmentDate());
        request.setAppointmentTime(req.getAppointmentTime());

        Boolean success = kebeleService.CreateBirthCertificateRequest(request, req.faydaId, token);
        if (success) {
            return requestService.createBabyBirthCertRequest(request);

        } else {
            return new ServiceResult<>(false, "request was not created", null);
        }

    }

    public ServiceResult<List<HouseResponse>> getAllHouse(String token) {
        List<House> houses = houseRepo.findAll();
        List<HouseResponse> response = new ArrayList<>();

        for (House house : houses) {
            UserResponse userres = userService.getUser(house.getOwner().getFaydaId(), token);
            PrivateUserResponse privateRes = new PrivateUserResponse(userres.getName(), userres.getFatherName(),
                    userres.getGrandFatherName(), userres.getEmail());
            HouseResponse res = new HouseResponse(house.getId(), privateRes, house.getRegion(), house.getCity(),
                    house.getSubcity());
            response.add(res);
        }
        return new ServiceResult<>(true, "success", response);
    }

    public ServiceResult<HouseResponse> getAHouse(long houseid, String token) {
        Optional<House> ophouse = houseRepo.findById(houseid);

        if (!ophouse.isPresent()) {
            return new ServiceResult<>(false, "house not found", null);
        }
        House house = ophouse.get();
        UserResponse userres = userService.getUser(house.getOwner().getFaydaId(), token);
        PrivateUserResponse privateRes = new PrivateUserResponse(userres.getName(), userres.getFatherName(),
                userres.getGrandFatherName(), userres.getEmail());

        HouseResponse response = new HouseResponse(house.getId(), privateRes, house.getRegion(), house.getCity(),
                house.getSubcity());
        return new ServiceResult<>(true, "success", response);

    }

    public ServiceResult<List<OwnersHouseResponse>> getOwnerHouse(String faydaID, String token) {
        List<House> houses = houseRepo.findByOwnerFaydaId(faydaID);
        List<OwnersHouseResponse> response = new ArrayList<>();

        for (House house : houses) {
            List<UserResponse> occupants = new ArrayList<>();
            List<Citizen> coccupants = house.getOccupants();

            for (Citizen citizen : coccupants) {
                UserResponse res = userService.getUser(citizen.getFaydaId(), token);
                occupants.add(res);
            }

            OwnersHouseResponse ownersHouseResponse = new OwnersHouseResponse(house.getId(), house.getRegion(),
                    house.getCity(),
                    house.getSubcity(), occupants, house.getRequest());

            response.add(ownersHouseResponse);
        }
        return new ServiceResult<>(true, "Success", response);

    }

    public ServiceResult<OwnersHouseResponse> getAOwnerHouse(String faydaID, long houseid, String token) {
        Optional<House> ophouse = houseRepo.findById(houseid);

        if (!ophouse.isPresent()) {
            return new ServiceResult<>(false, "house not found", null);
        }
        House house = ophouse.get();
        if (house.getOwner().getFaydaId() != faydaID) {
            return new ServiceResult<>(false, "Access Denied", null);
        }

        List<UserResponse> occupants = new ArrayList<>();
        List<Citizen> coccupants = house.getOccupants();

        for (Citizen citizen : coccupants) {
            UserResponse res = userService.getUser(citizen.getFaydaId(), token);
            occupants.add(res);
        }

        OwnersHouseResponse ownersHouseResponse = new OwnersHouseResponse(house.getId(), house.getRegion(),
                house.getCity(),
                house.getSubcity(), occupants, house.getRequest());

        return new ServiceResult<>(true, "Success", ownersHouseResponse);

    }

    @Transactional
    public ServiceResult<IdRequest> updateIdRequest(UpdateData data) {
        IdRequest req = requestService.updateIdRequestResult(data);
        if (req == null) {
            return new ServiceResult<>(false, "Request not found", null);
        }
        if (req.getStatus().toString().equals("Accepted")) {

            Optional<Citizen> opcit = citizenRepo.findById(req.getOwnerFayda());

            if (!opcit.isPresent()) {
                return new ServiceResult<>(false, "Citizen not found", null);
            }

            Citizen cit = opcit.get();

            DigitalId id = new DigitalId(req.getHouseid());

        }
    }

    public ServiceResult<BirthCertRequest> updateAbirthRequest(UpdateData data) {
        BirthCertRequest req = requestService.udpateABirthRequestResult(data);
        if (req == null) {
            return new ServiceResult<>(false, "Request not found", null);
        }
    }

    public ServiceResult<BabyBirthCertRequest> updatecbirthRequest(BabyBirthStatusUpdate data) {
        List<BabyBirthCertRequest> req = requestService.updatecBirthRequest(data,
                data.getBabyFayda());

        if (req == null) {
            return new ServiceResult<>(false, "Request not found", null);
        }
    }

}
