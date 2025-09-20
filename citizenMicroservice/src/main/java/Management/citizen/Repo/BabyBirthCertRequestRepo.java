package Management.citizen.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Management.citizen.Model.BabyBirthCertRequest;

@Repository
public interface BabyBirthCertRequestRepo extends JpaRepository<BabyBirthCertRequest, Long> {
    BabyBirthCertRequest findByFaydaIdAndBabyFaydaId(String faydaId, String babyFaydaId);
}
