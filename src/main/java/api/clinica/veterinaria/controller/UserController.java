package api.clinica.veterinaria.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import api.clinica.veterinaria.dto.UserRequest;
import api.clinica.veterinaria.dto.UserResponse;
import api.clinica.veterinaria.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping
	public List<UserResponse> listarTodos() {
		return userService.listarTodos();
	}

	@GetMapping("/{id}")
	public ResponseEntity<UserResponse> buscarPorId(@PathVariable Long id) {
		return userService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<UserResponse> salvar(@RequestBody UserRequest userRequest) {
		UserResponse novoUser = userService.salvar(userRequest);
		return new ResponseEntity<>(novoUser, HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<UserResponse> atualizar(@PathVariable Long id, @RequestBody UserRequest userRequest) {
		return userService.atualizar(id, userRequest).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		userService.deletar(id);
		return ResponseEntity.noContent().build();
	}
}