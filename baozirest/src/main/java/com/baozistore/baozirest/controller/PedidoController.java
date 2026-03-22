package com.baozistore.baozirest.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baozistore.baozirest.model.Pedido;
import com.baozistore.baozirest.repository.ClienteRepository;
import com.baozistore.baozirest.repository.PedidoRepository;
import com.baozistore.baozirest.repository.ProdutoRepository;


@RestController
@RequestMapping("/pedidos")
public class PedidoController {

	private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(PedidoRepository pedidoRepository, 
                            ClienteRepository clienteRepository, 
                            ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Pedido pedido) {
        var clienteOpt = clienteRepository.findById(pedido.getCliente().getId());
        if (clienteOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Cliente não encontrado");
        }

        var produtoOpt = produtoRepository.findById(pedido.getProduto().getId());
        if (produtoOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Produto não encontrado");
        }

        pedido.setCliente(clienteOpt.get());
        pedido.setProduto(produtoOpt.get());

        Pedido salvo = pedidoRepository.save(pedido);
        return ResponseEntity.ok(salvo);
    }
    
	@GetMapping
	public List<Pedido> findAll() {
		return pedidoRepository.findAll();
	}
	
	@GetMapping(path = {"/{id}"})
	public ResponseEntity<?> findById(@PathVariable long id){
		return pedidoRepository.findById(id).map(record -> ResponseEntity.ok().body(record))
				.orElse(ResponseEntity.notFound().build());
	}
	
	
	@DeleteMapping(path = {"/{id}"})
	public ResponseEntity<?> delete(@PathVariable long id){
		return pedidoRepository.findById(id).map(record -> {
			pedidoRepository.deleteById(id);
			return ResponseEntity.ok().build();
		}).orElse(ResponseEntity.notFound().build());
	}
	
}

