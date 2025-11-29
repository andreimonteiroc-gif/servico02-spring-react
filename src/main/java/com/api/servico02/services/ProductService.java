package com.api.servico02.services;

import com.api.servico02.models.Product;
import com.api.servico02.repositories.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

	private final ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	public List<Product> findAll() {
		return productRepository.findAll();
	}

	public Product findById(Long id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));
	}

	public Product save(Product product) {
		return productRepository.save(product);
	}

	public Product update(Long id, Product product) {
		Product existingProduct = findById(id);
		product.setId(existingProduct.getId());
		return productRepository.save(product);
	}

	public void delete(Long id) {
		Product product = findById(id);
		productRepository.delete(product);
	}
}
