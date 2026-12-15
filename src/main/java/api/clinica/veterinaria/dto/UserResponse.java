package api.clinica.veterinaria.dto;

import api.clinica.veterinaria.enums.Perfil;

public class UserResponse {
	private Long id;
	private String nome;
	private Perfil tipo;

	public UserResponse() {
	}

	public UserResponse(Long id, String nome, Perfil tipo) {
		this.id = id;
		this.nome = nome;
		this.tipo = tipo;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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
