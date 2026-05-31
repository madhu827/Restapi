package com.example.RestApi.Service;

import com.example.RestApi.Repository.ProductRepo;
import com.example.RestApi.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepo repo;
    public List<Product> getallproducts() {
        return repo.findAll();
    }

    public Optional<Product> getproductbyid(int prodId) {
        return repo.findById(prodId);
    }

    public void addproduct(Product prod) {
        repo.save(prod);
    }

    public void updateproduct(Product prod) {
        repo.save(prod);
    }

    public void deleteproduct(int prodId) {
        repo.deleteById(prodId);
    }
}
