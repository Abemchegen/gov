package Management.citizen.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import Management.citizen.Model.Citizen;

public interface CitizenRepo extends JpaRepository<Citizen, String> {

}