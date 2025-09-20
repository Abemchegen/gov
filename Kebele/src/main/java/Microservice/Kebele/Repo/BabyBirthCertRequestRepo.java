package Microservice.Kebele.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Microservice.Kebele.Model.KebeleBabyBirthCertRequest;

@Repository
public interface BabyBirthCertRequestRepo extends JpaRepository<KebeleBabyBirthCertRequest, Long> {

}
