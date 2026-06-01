package com.java.junit.repository;

import com.java.junit.model.Product;

import java.util.List;
import java.util.Optional;

public class ProductRepository {
    private final List<Product> products;

    public ProductRepository(List<Product> products) {
        this.products = products;
    }

    public List<Product> findAll(){
        return products;
    }
    public Optional<Product> findBYId(int id){
        return products.stream().filter(p->p.getId()==id).findFirst();
    }
    public Product update(Product product){
        return (Product) products.stream().filter(p->p.getId()==product.getId()).map(p->{
            p.setName(product.getName());
            p.setMaxRetailPrice(product.getMaxRetailPrice());
            p.setDicountPercentage(p.getDicountPercentage());
            p.setAvailable(product.isAvailable());
            p.setCompany(product.getCompany());
            p.setCategory(product.getCategory());
            p.setManufacturedYear(product.getManufacturedYear());
            p.setRating(p.getRating());
            return p;
        });
    }
    public void delete(int id){
        products.removeIf(p->p.getId()==id);
    }
}
