package com.example.RestApi.Controller;

import com.example.RestApi.Service.ProductService;
import com.example.RestApi.model.Product;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {
    @Autowired
    private ProductService service;
    @GetMapping("/products")
    public List<Product> getallproducts(){
        return service.getallproducts();

    }
    @GetMapping("/products/{prodId}")
    public Optional<Product> getproductbyid(@PathVariable int prodId){
        return service.getproductbyid(prodId);
        
    }
    @PutMapping("/products")
    public void addproduct(@RequestBody Product prod){
        service.addproduct(prod);
    }
    @PostMapping("/products")
    public void updateproduct(@RequestBody Product prod){
        service.updateproduct(prod);
    }
    @DeleteMapping("/products/{prodId}")
    public void deleteproduct(@PathVariable int prodId){
        service.deleteproduct(prodId);
    }
    @GetMapping("csrftoken")
    public CsrfToken getcsrftoken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }
}
