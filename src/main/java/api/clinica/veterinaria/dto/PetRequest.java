package api.clinica.veterinaria.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PetRequest {
	@NotBlank(message = "Nome é obrigatório")
	private String nome;

	@NotBlank(message = "Espécie é obrigatório")
	private String especie;

	@NotNull(message = "Data de nascimento é obrigatória")
	private LocalDate dataNascimento;

	
	public PetRequest() {
	}

	public PetRequest(String nome, String especie, LocalDate dataNascimento) {
		this.nome = nome;
		this.especie = especie;
		this.dataNascimento = dataNascimento;
	}

	// Getters e Setters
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
