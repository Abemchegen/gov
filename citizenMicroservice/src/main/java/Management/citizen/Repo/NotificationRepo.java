package Management.citizen.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import Management.citizen.Model.Notification;

public interface NotificationRepo extends JpaRepository<Notification, Long> {

}
