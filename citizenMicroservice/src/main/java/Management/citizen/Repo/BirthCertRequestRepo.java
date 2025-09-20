package Management.citizen.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Management.citizen.Model.BirthCertRequest;

@Repository
public interface BirthCertRequestRepo extends JpaRepository<BirthCertRequest, Long> {
    BirthCertRequest findByFaydaId(String faydaId);
}
