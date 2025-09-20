package Microservice.Kebele.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Microservice.Kebele.Model.KebeleIdRequest;

@Repository
public interface IdRequestRepo extends JpaRepository<KebeleIdRequest, Long> {

}
