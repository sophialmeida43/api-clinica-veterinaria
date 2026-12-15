package api.clinica.veterinaria.dto;

import api.clinica.veterinaria.enums.Perfil;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserRequest {
	@NotBlank(message = "Nome é obrigatório")
	private String nome;

	@NotNull(message = "Tipo é obrigatório")
	private Perfil tipo;

	public UserRequest() {
	}

	public UserRequest(String nome, Perfil tipo) {
		this.nome = nome;
		this.tipo = tipo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Perfil getTipo() {
		return tipo;
	}

	public void setTipo(Perfil tipo) {
		this.tipo = tipo;
	}
}
