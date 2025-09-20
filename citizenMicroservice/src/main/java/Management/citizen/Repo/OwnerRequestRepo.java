package Management.citizen.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Management.citizen.Model.OwnerRequest;
import java.util.List;

@Repository
public interface OwnerRequestRepo extends JpaRepository<OwnerRequest, Long> {

    List<OwnerRequest> findByOwnerFayda(String ownerFayda);

}
