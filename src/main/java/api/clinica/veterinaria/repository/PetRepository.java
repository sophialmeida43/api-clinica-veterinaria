package api.clinica.veterinaria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import api.clinica.veterinaria.entidades.Pet;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {

}
