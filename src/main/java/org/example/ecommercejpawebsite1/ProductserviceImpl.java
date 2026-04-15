package org.example.ecommercejpawebsite1;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductserviceImpl implements ProductService{

    private final ProductRepository repo;

    public ProductserviceImpl(ProductRepository repo){
        this.repo=repo;
    }

    @Override
    public Product createProduct(Product product){
        product.setId(System.currentTimeMillis());
        product.setCreatedAt(LocalDateTime.now());
        return repo.save(product);
    }
    public List<Product> getAllProducts(){
        return repo.findAll();
    }
}
