package api.clinica.veterinaria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import api.clinica.veterinaria.entidades.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
