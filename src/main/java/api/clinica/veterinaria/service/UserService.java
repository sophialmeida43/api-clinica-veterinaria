package api.clinica.veterinaria.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import api.clinica.veterinaria.dto.UserRequest;
import api.clinica.veterinaria.dto.UserResponse;
import api.clinica.veterinaria.entidades.User;
import api.clinica.veterinaria.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;

	UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public List<UserResponse> listarTodos() {
		List<User> users = userRepository.findAll();
		return users.stream().map(user -> new UserResponse(user.getId(), user.getNome(), user.getTipo()))
				.collect(Collectors.toList());
	}

	public Optional<UserResponse> buscarPorId(Long id) {
		Optional<User> userOpt = userRepository.findById(id);
		return userOpt.map(user -> new UserResponse(user.getId(), user.getNome(), user.getTipo()));
	}

	public UserResponse salvar(UserRequest userRequest) {
		User user = new User();
		user.setNome(userRequest.getNome());
		user.setTipo(userRequest.getTipo());
		User savedUser = userRepository.save(user);
		return new UserResponse(savedUser.getId(), savedUser.getNome(), savedUser.getTipo());
	}

	public Optional<UserResponse> atualizar(Long id, UserRequest userRequest) {
		Optional<User> userOpt = userRepository.findById(id);
		if (userOpt.isPresent()) {
			User user = userOpt.get();
			user.setNome(userRequest.getNome());
			user.setTipo(userRequest.getTipo());
			User updatedUser = userRepository.save(user);
			return Optional.of(new UserResponse(updatedUser.getId(), updatedUser.getNome(), updatedUser.getTipo()));
		}
		return Optional.empty();
	}

	public void deletar(Long id) {
		if (!userRepository.existsById(id)) {
			throw new RuntimeException("Usuário não encontrado");
		}
		userRepository.deleteById(id);
	}
}
