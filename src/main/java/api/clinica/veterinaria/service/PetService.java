package api.clinica.veterinaria.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import api.clinica.veterinaria.dto.PetRequest;
import api.clinica.veterinaria.dto.PetResponse;
import api.clinica.veterinaria.entidades.Pet;
import api.clinica.veterinaria.repository.PetRepository;

@Service
public class PetService {

	private final PetRepository petRepository;

	PetService(PetRepository petRepository) {
		this.petRepository = petRepository;
	}

	public List<PetResponse> listarTodos() {
		List<Pet> pets = petRepository.findAll();

		return pets.stream()
				.map(pet -> new PetResponse(pet.getId(), pet.getNome(), pet.getEspecie(), pet.getDataNascimento()))
				.collect(Collectors.toList());
	}

	public Optional<PetResponse> buscarPorId(Long id) {
		Optional<Pet> petOpt = petRepository.findById(id);
		return petOpt
				.map(pet -> new PetResponse(pet.getId(), pet.getNome(), pet.getEspecie(), pet.getDataNascimento()));
	}

	public PetResponse salvar(PetRequest petRequest) {
		Pet pet = new Pet();
		pet.setNome(petRequest.getNome());
		pet.setEspecie(petRequest.getEspecie());
		pet.setDataNascimento(petRequest.getDataNascimento());
		Pet savedPet = petRepository.save(pet);
		return new PetResponse(savedPet.getId(), savedPet.getNome(), savedPet.getEspecie(),
				savedPet.getDataNascimento());
	}

	public Optional<PetResponse> atualizar(Long id, PetRequest petRequest) {
		Optional<Pet> petOpt = petRepository.findById(id);
		if (petOpt.isPresent()) {
			Pet pet = petOpt.get();
			pet.setNome(petRequest.getNome());
			pet.setEspecie(petRequest.getEspecie());
			pet.setDataNascimento(petRequest.getDataNascimento());
			Pet updatedPet = petRepository.save(pet);
			return Optional.of(new PetResponse(updatedPet.getId(), updatedPet.getNome(), updatedPet.getEspecie(),
					updatedPet.getDataNascimento()));
		}
		return Optional.empty();
	}

	public void deletar(Long id) {
		if (!petRepository.existsById(id)) {
			throw new RuntimeException("Pet não encontrado");
		}
		petRepository.deleteById(id);
	}
}
