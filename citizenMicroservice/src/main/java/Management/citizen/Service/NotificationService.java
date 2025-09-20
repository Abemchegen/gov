package Management.citizen.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import Management.citizen.DTO.Response.ServiceResult;
import Management.citizen.Model.Notification;
import Management.citizen.Repo.NotificationRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepo notificationRepo;

    public ServiceResult<List<Notification>> getAllNotifications() {
        List<Notification> notifications = notificationRepo.findAll();

        return new ServiceResult<>(true,
                "A request has been sent to the owner of this house to approve the identity issual request",
                notifications);
    }

    public ServiceResult<Notification> getNotificationById(long notificationid) {
        Optional<Notification> notification = notificationRepo.findById(notificationid);
        if (!notification.isPresent()) {
            return new ServiceResult<>(false, "Notification not found", null);
        }
        return new ServiceResult<>(true,
                "A request has been sent to the owner of this house to approve the identity issual request",
                notification.get());
    }
}
