package com.apex.eqp.inventory.services;

import java.util.Collection;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.apex.eqp.inventory.entities.Product;
import com.apex.eqp.inventory.helpers.ProductFilter;
import com.apex.eqp.inventory.repositories.InventoryRepository;
import com.apex.eqp.inventory.repositories.RecalledProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final InventoryRepository inventoryRepository;
	private final RecalledProductRepository recalledProductRepository;

	@Transactional
	public Product save(Product product) {
		return inventoryRepository.save(product);
	}

	/*
	 * add a
	 */
	public Collection<Product> getAllProduct() {
		ProductFilter filter = new ProductFilter(null);

		return filter.removeRecalledFrom(inventoryRepository.findAll());
	}

	public Optional<Product> findById(Integer id) {
		return inventoryRepository.findById(id);
	}

	public Product updateProduct(Integer id, Product updatedProduct) {
		return inventoryRepository.findById(id).map(product -> {
			product.setName(updatedProduct.getName());
			product.setPrice(updatedProduct.getPrice());
			product.setQuantity(updatedProduct.getQuantity());
			return inventoryRepository.save(product);
		}).orElseThrow(() -> new RuntimeException("Product not found with id " + id));
	}
	
	public void deleteProduct(Integer id) {
		inventoryRepository.deleteById(id);
	}

}
