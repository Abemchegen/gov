package Microservice.Kebele.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Microservice.Kebele.Model.KebeleBirthCertRequest;

@Repository
public interface BirthCertRequestRepo extends JpaRepository<KebeleBirthCertRequest, Long> {

}
