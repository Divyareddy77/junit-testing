package com.java.junit.service;


import com.java.junit.exception.ProductNotFoundException;
import com.java.junit.model.Product;
import com.java.junit.repository.ProductRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getProductsByAvailability(boolean isAvailable) {
        return productRepository.findAll().stream().filter(p->p.isAvailable()==isAvailable).toList();
    }

    public List<Product> getProductByCategory(String category) {
        return productRepository.findAll().stream().filter(p-> p.getCategory().equals(category)).toList();
    }

    public Product getProductById(int id) throws ProductNotFoundException {
        return productRepository.findBYId(id).orElseThrow(()->new ProductNotFoundException("Product not found with id "+ id));
    }

    public List<String> getAllCategories() {
        return productRepository.findAll().stream().map(Product::getCategory).distinct().toList();
    }

    public List<Product> getProductsWithPriceGreaterThan(int price) {
        return productRepository.findAll().stream().filter(p->p.getMaxRetailPrice()>price).toList();

    }

    public List<String> getNamesOfAllProducts() {
        return productRepository.findAll().stream().map(Product::getName).toList();
    }

    public int getCountOfProductsAvailable() {
        return (int) productRepository.findAll().stream().filter(Product::isAvailable).count();
    }

    public boolean anyProductFromGivenCompany(String company) {
        return productRepository.findAll().stream().anyMatch(p->p.getCompany().equals(company));
    }

    public boolean areALlProductsAvailable() {
        return productRepository.findAll().stream().allMatch(Product::isAvailable);
    }

    public Optional<Product> getFirstProduct() {
        return productRepository.findAll().stream().findFirst();
    }

    public List<Product> getTopNMostExpensiveProducts(int N) {
        return productRepository.findAll().stream().sorted(Comparator.comparing(Product::getMaxRetailPrice).reversed()).limit(N).toList();
    }

    public List<Product> getProductsByPriceInAscending() {
        return productRepository.findAll().stream().sorted(Comparator.comparing(Product::getMaxRetailPrice)).toList();
    }

    public List<Product> getProductsByNameInDescending() {
        return productRepository.findAll().stream().sorted(Comparator.comparing(Product::getName).reversed()).toList();
    }

    public Double sumOfAllProductPrices() {
        return productRepository.findAll().stream().mapToDouble(Product::getMaxRetailPrice).sum();
    }

    public int priceAfterApplyingDiscounts() {
        return productRepository.findAll().stream().mapToInt(p->p.getMaxRetailPrice()-((p.getMaxRetailPrice()*p.getDicountPercentage())/100)).sum();
    }

    public List<Product> getProductsManufacturedAfterYear(int year) {
        return productRepository.findAll().stream().filter(p->p.getManufacturedYear()>year).toList();
    }

    public List<Product> getAvailableAndPriceGreaterThan(int price) {
        return productRepository.findAll().stream().filter(p->p.isAvailable() && p.getMaxRetailPrice() > price).toList();
    }

    public Map<String, Long> countOfProductsInCategory() {
        return productRepository.findAll().stream().collect(Collectors.groupingBy(Product::getCategory,Collectors.counting()));
    }

    public Map<String, List<Product>> groupProductsByCategory() {
        return productRepository.findAll().stream().collect(Collectors.groupingBy(Product::getCategory));
    }

    public Map<String, List<Product>> groupProductsByCompany() {
        return productRepository.findAll().stream().collect(Collectors.groupingBy(Product::getCompany));
    }

    public Map<Boolean, List<Product>> partitionIntoAvailableAndUnavailable() {
        return productRepository.findAll().stream().collect(Collectors.partitioningBy(Product::isAvailable));
    }

    public Optional<Product> getMostExpensiveProduct() {
        return productRepository.findAll().stream().max(Comparator.comparing(Product::getMaxRetailPrice));
    }

    public Optional<Product> getCheapestProduct() {
        return productRepository.findAll().stream().min(Comparator.comparing(Product::getMaxRetailPrice));
    }

    public Map<Integer, Product> mapOfProductIdToProduct() {
        return productRepository.findAll().stream().collect(Collectors.toMap(Product::getId,p->p));
    }

    public Map<String, Double> averagePriceOfProductsPerCategory() {
        return productRepository.findAll().stream().collect(Collectors.groupingBy(Product::getCategory,Collectors.averagingDouble(Product::getMaxRetailPrice)));
    }

    public List<String> getNames() {
        return productRepository.findAll().stream().map(Product :: getName).toList();
    }

}

