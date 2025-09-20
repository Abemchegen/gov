package Management.citizen.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Management.citizen.Model.IdRequest;

@Repository
public interface IdRequestRepo extends JpaRepository<IdRequest, Long> {
    IdRequest findByRequesterFayda(String requesterFayda);
}
