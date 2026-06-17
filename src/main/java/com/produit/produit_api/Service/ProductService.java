package com.produit.produit_api.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.produit.produit_api.Modele.Product;
import com.produit.produit_api.Repository.ProductRepository;

import io.micrometer.common.lang.NonNull;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Récupérer tous les produits
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    // Récupérer un produit par ID
    @SuppressWarnings("deprecation")
    public Optional<Product> findById(@NonNull Long id) {
        return productRepository.findById(id);
    }

    // Créer un produit
    public Product save(@SuppressWarnings("deprecation") @NonNull Product product) {
        return productRepository.save(product);
    }

    // Mettre à jour un produit
    public Optional<Product> update(@SuppressWarnings("deprecation") @NonNull Long id, Product updatedProduct) {
        return productRepository.findById(id).map(existing -> {
            existing.setNom(updatedProduct.getNom());
            existing.setPrix(updatedProduct.getPrix());
            existing.setQuantite(updatedProduct.getQuantite());
            return productRepository.save(existing);
        });
    }

    // Supprimer un produit
    @SuppressWarnings("deprecation")
    public boolean deleteById(@NonNull Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
