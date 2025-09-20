package User.Management.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import User.Management.Model.User;

@Repository
public interface UserRepo extends JpaRepository<User, String> {
}
