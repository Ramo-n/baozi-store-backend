package com.baozistore.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.baozistore.exception.ResourceNotFoundException;
import com.baozistore.model.Product;
import com.baozistore.repository.ProductRepository;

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
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
    }

    public Product create(Product product) {
        product.setId(null);
        if (product.getEstoque() == null) {
            product.setEstoque(true);
        }
        return productRepository.save(product);
    }

    public Product update(Long id, Product product) {
        Product existing = findById(id);
        existing.setNome(product.getNome());
        existing.setDescricao(product.getDescricao());
        existing.setPreco(product.getPreco());
        if (product.getEstoque() != null) {
            existing.setEstoque(product.getEstoque());
        }
        return productRepository.save(existing);
    }

    public void delete(Long id) {
        Product existing = findById(id);
        productRepository.delete(existing);
    }
}
