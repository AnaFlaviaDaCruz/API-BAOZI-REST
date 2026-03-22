package com.baozistore.baozirest.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;

@Entity
@Table(name= "clientes")
public class Cliente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="nome", nullable=false, length=60)
	private String nome;
	
	@Column(name = "cliente_desde", nullable=false, columnDefinition="DATE")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate clienteDesde;
	
	public Cliente() {}
	
	public Cliente(String nome, LocalDate clienteDesde) {
		this.nome = nome;
		this.clienteDesde = clienteDesde;
	}
	
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	
	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }
	
	public LocalDate getClienteDesde() { return clienteDesde; }
	public void setClienteDesde( LocalDate clienteDesde) { this.clienteDesde = clienteDesde; }
}
