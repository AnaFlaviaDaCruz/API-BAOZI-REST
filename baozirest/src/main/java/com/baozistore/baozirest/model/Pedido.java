package com.baozistore.baozirest.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.*;

@Entity
@Table(name="pedidos")
@JsonPropertyOrder({ "id", "quantidade", "cliente", "produto" })
public class Pedido {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="cliente_id", nullable=false)
	private Cliente cliente;
	
	@ManyToOne
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;
	
	@Column(name="quantidade", nullable=false)
	private Integer quantidade;
	
	public Pedido() {}
	
	public Pedido(Cliente cliente, Produto produto, Integer quantidade) {
		this.cliente = cliente;
		this.produto = produto;
		this.quantidade = quantidade;
	}
	
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	
	public Cliente getCliente() { return cliente; }
	public void setCliente(Cliente cliente) { this.cliente = cliente; }
	
	public Produto getProduto() { return produto; }
	public void setProduto(Produto produto) { this.produto = produto; }
	
	public Integer getQuantidade() { return quantidade; }
	public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
	
	
}
