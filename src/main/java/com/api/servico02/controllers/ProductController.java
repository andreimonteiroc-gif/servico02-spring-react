package com.api.servico02.controllers;

import com.api.servico02.models.Product;
import com.api.servico02.services.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Products", description = "Endpoints para gerenciamento de produtos")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping
	@Operation(summary = "Lista todos os produtos")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Lista de produtos retornada com sucesso")
	})
	public ResponseEntity<List<Product>> findAll() {
		return ResponseEntity.ok(productService.findAll());
	}

	@GetMapping("/{id}")
	@Operation(summary = "Busca um produto pelo ID")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Produto encontrado"),
		@ApiResponse(responseCode = "404", description = "Produto não encontrado")
	})
	public ResponseEntity<Product> findById(@PathVariable Long id) {
		return ResponseEntity.ok(productService.findById(id));
	}

	@PostMapping
	@Operation(summary = "Cria um novo produto")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "201", description = "Produto criado com sucesso"),
		@ApiResponse(responseCode = "400", description = "Dados inválidos")
	})
	public ResponseEntity<Product> create(@Valid @RequestBody Product product) {
		Product savedProduct = productService.save(product);
		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(savedProduct.getId())
				.toUri();
		return ResponseEntity.created(location).body(savedProduct);
	}

	@PutMapping("/{id}")
	@Operation(summary = "Atualiza um produto existente")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Produto atualizado com sucesso"),
		@ApiResponse(responseCode = "404", description = "Produto não encontrado"),
		@ApiResponse(responseCode = "400", description = "Dados inválidos")
	})
	public ResponseEntity<Product> update(@PathVariable Long id, @Valid @RequestBody Product product) {
		return ResponseEntity.ok(productService.update(id, product));
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Remove um produto")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "204", description = "Produto removido com sucesso"),
		@ApiResponse(responseCode = "404", description = "Produto não encontrado")
	})
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		productService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
