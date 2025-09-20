package Management.citizen.Controller;

import org.springframework.web.bind.annotation.RestController;

import Management.citizen.DTO.Response.ServiceResult;
import Management.citizen.Model.Notification;
import Management.citizen.Service.NotificationService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/notification")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping
    public ResponseEntity<?> getAllNotification() {
        ServiceResult<List<Notification>> resp = notificationService.getAllNotifications();
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());

    }

    @GetMapping("/{notificationid}")
    public ResponseEntity<?> getNotificationById(@PathVariable long notificationid) {
        ServiceResult<Notification> resp = notificationService.getNotificationById(notificationid);
        if (!resp.isSuccess()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(resp.getMessage());
        }
        return ResponseEntity.ok(resp.getData());

    }

}
