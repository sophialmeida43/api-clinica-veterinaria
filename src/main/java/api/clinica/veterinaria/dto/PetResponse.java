package api.clinica.veterinaria.dto;

import java.time.LocalDate;

public class PetResponse {
	private Long id;
	private String nome;
	private String especie;
	private LocalDate dataNascimento;

	public PetResponse() {
	}

	public PetResponse(Long id, String nome, String especie, LocalDate dataNascimento) {
		this.id = id;
		this.nome = nome;
		this.especie = especie;
		this.dataNascimento = dataNascimento;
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

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}
}
