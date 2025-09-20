package MicroService.Fayda.Repo;

import MicroService.Fayda.Model.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FaydaRepo extends JpaRepository<User, String> {

}
