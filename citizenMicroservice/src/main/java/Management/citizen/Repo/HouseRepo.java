package Management.citizen.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import Management.citizen.Model.House;

public interface HouseRepo extends JpaRepository<House, Long> {
    List<House> findByOwnerFaydaId(String faydaId);
}