package api.clinica.veterinaria.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import api.clinica.veterinaria.dto.PetRequest;
import api.clinica.veterinaria.dto.PetResponse;
import api.clinica.veterinaria.service.PetService;

@RestController
@RequestMapping("/pets")
public class PetController {

	private final PetService petService;

	public PetController(PetService petService) {
		this.petService = petService;
	}

	@GetMapping
	public List<PetResponse> listarTodos() {
		return petService.listarTodos();
	}

	@GetMapping("/{id}")
	public ResponseEntity<PetResponse> buscarPorId(@PathVariable Long id) {
		return petService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<PetResponse> salvar(@RequestBody PetRequest petRequest) {
		PetResponse novoPet = petService.salvar(petRequest);
		return new ResponseEntity<>(novoPet, HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<PetResponse> atualizar(@PathVariable Long id, @RequestBody PetRequest petRequest) {
		return petService.atualizar(id, petRequest).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		petService.deletar(id);
		return ResponseEntity.noContent().build();
	}
}