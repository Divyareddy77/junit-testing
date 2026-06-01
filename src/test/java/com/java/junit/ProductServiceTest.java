package com.java.junit;

import com.java.junit.exception.CustomerNotFoundException;
import com.java.junit.exception.ProductNotFoundException;
import com.java.junit.model.Customer;
import com.java.junit.model.Product;
import com.java.junit.repository.ProductRepository;
import com.java.junit.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {
    private List<Product> products;
    private ProductRepository productRepository;
    private ProductService productService;
    @BeforeEach
    void setUp(){
        products = new ArrayList<>(List.of(Product.builder()
                        .id(1)
                        .name("phone")
                        .category("Electronics")
                        .company("Apple")
                        .dicountPercentage(5)
                        .isAvailable(true)
                        .manufacturedYear(2023)
                        .maxRetailPrice(100000)
                        .rating(4.3)
                        .build(),
            Product.builder()
                    .id(2)
                    .name("Laptop")
                    .company("Dell")
                    .maxRetailPrice(90000)
                    .category("Electronics")
                    .manufacturedYear(2023)
                    .isAvailable(false)
                    .dicountPercentage(5)
                    .rating(4.3)
                    .build()));
             productRepository = new ProductRepository(products);
             productService = new ProductService(productRepository);
    }
    @Test
    @DisplayName("should return available products when available")
    void shouldReturnAvailableProductsWhenAvailable(){
        List<Product> result = productService.getProductsByAvailability(true);
        assertEquals(1,result.size(),"There should be one available product");
        assertTrue(result.stream().allMatch(Product :: isAvailable));
    }
    @Test
    @DisplayName("should return unavailable products when unavailable")
    void shouldReturnUnavailableProductsWhenUnavailable(){
        List<Product> result = productService.getProductsByAvailability(false);
        assertEquals(1,result.size(),"There should be one unavailable product");
        assertFalse(result.get(0).isAvailable());
    }
    @Test
    @DisplayName("Should return product of given category")
    void shouldReturnProductOfGivenCategory(){
        List<Product> results = productService.getProductByCategory("Electronics");
        assertEquals(2,results.size(),"There should be 2 products in Electronics");
    }
    @Test
    @DisplayName("should return empty list when category not found")
    void shouldReturnEmptyListWhenCategoryIsNotFound(){
        List<Product> result = productService.getProductByCategory("Furniture");
        assertTrue(result.isEmpty());
    }
    @Test
    @DisplayName("Should return product when valid id is provided")
    void shouldReturnProductWhenValidIdIsProvided(){
        Product product = productService.getProductById(1);
        assertNotNull(product,"product should not be null");
        assertEquals(1,product.getId(),"Id should be 1");
        assertEquals("phone",product.getName(),"Name should be phone");
    }
    @Test
    @DisplayName("should throw exception when id is not found")
    void shouldThrowExceptionWhenIdIsNotFound(){
        assertThrows(ProductNotFoundException.class,() ->productService.getProductById(3),"product not found with id 3");

    }
    @Test
    @DisplayName("Should return distinct categories")
    void shouldReturnDistinctCategories(){
        List<String> result = productService.getAllCategories();
        assertEquals(1,result.size(),"should have only one category");
        assertTrue(result.contains("Electronics"));
    }
    @Test
    @DisplayName("should return products greater than given price")
    void shouldReturnProductsWhenPriceIsGreaterThanGivenPrice(){
        List<Product> result = productService.getProductsWithPriceGreaterThan(95000);
        assertEquals(1,result.size(),"should have only 1 product");
        assertEquals("phone",result.get(0).getName(),"product name should be phone");
    }
    @Test
    @DisplayName("should return empty list when no product is greater than given price")
        void shouldReturnEmptyListWhenNoProductIsGreaterThanGivenPrice() {
        List<Product> result = productService.getProductsWithPriceGreaterThan(200000);
        assertTrue(result.isEmpty());
    }
    @Test
    @DisplayName("should return names of all products")
    void shouldReturnNamesOfAllProducts(){
        List<String> result = productService.getNamesOfAllProducts();
        assertEquals("phone",result.get(0));
        assertEquals(2,result.size());
    }
    @Test
    @DisplayName("Should return count of all available products")
    void shouldReturnCountOfAllAvailableProducts(){
        int result = productService.getCountOfProductsAvailable();
        assertEquals(1,result);
    }
    @Test
    @DisplayName("Should return true when company exists")
    void shouldReturnTrueWhenCompanyExists(){
        assertTrue(productService.anyProductFromGivenCompany("Dell"));
    }
    @Test
    @DisplayName("Should return false when company does not exists")
    void shouldReturnFalseWhenCompanyDoesNotExists(){
        assertFalse(productService.anyProductFromGivenCompany("HP"));
    }
    @Test
    @DisplayName("should return false when all products are not available")
    void shouldReturnFalseWhenAllProductsAreNotAvailable(){
        assertFalse(productService.areALlProductsAvailable());
    }
    @Test
    @DisplayName("Should return first product")
    void shouldReturnFirstProduct(){
        Optional<Product> result = productService.getFirstProduct();
        assertTrue(result.isPresent());
        assertEquals("phone",result.get().getName());
    }
    @Test
    @DisplayName("should return optional when no products")
    void shouldReturnOptionalWhenNoProducts(){
        ProductService productService1 = new ProductService(new ProductRepository(new ArrayList<>()));
        Optional<Product> result = productService1.getFirstProduct();
        assertTrue(result.isEmpty());
    }
    @Test
    @DisplayName("Should return 2 products when N is two")
    void shouldReturnTwoProductsWhenNIsTwo(){
        List<Product> result = productService.getTopNMostExpensiveProducts(2);
        assertEquals(2,result.size());
        assertEquals("phone",result.get(0).getName());
    }
    @Test
    @DisplayName("should return empty list when n is zero")
    void shouldReturnEmptyListWhenNIsZero(){
        assertTrue(productService.getTopNMostExpensiveProducts(0).isEmpty());
    }
    @Test
    @DisplayName("should return products sorted by ascending order")
    void shouldReturnProductsSortedByAscendingOrder(){
        List<Product> result = productService.getProductsByPriceInAscending();
        assertEquals("Laptop",result.get(0).getName());
        assertEquals("phone",result.get(1).getName());
    }
    @Test
    @DisplayName("should display products sorted by name in descending")
    void shouldReturnProductsSortedByNamesInDescendingOrder(){
        List<Product> result = productService.getProductsByNameInDescending();
        assertEquals("phone",result.get(0).getName());
        assertEquals("Laptop",result.get(1).getName());
    }
    @Test
    @DisplayName("should return sum of prices")
    void shouldReturnSumOfAllPrices(){
        assertEquals(190000,productService.sumOfAllProductPrices());
    }
    @Test
    @DisplayName("Should return 0 when no product exists")
    void shouldReturnZeroWhenNoProductExists(){
        ProductService productService1 = new ProductService(new ProductRepository(new ArrayList<>()));
        assertEquals(0.0,productService1.sumOfAllProductPrices());
    }
    @Test
    @DisplayName("should return total price after discount")
    void shouldReturnTotalPriceAfterDiscount(){
        assertEquals(180500,productService.priceAfterApplyingDiscounts());
    }
    @Test
    @DisplayName("should return products manufactured after given year")
    void shouldReturnProductsManufacturedAfterGivenYear(){
        assertEquals(2,productService.getProductsManufacturedAfterYear(2022).size());
    }
    @Test
    @DisplayName("should return empty list when no products found after given year")
    void shouldReturnEmptyListWhenNoProductsFoundAfterGivenManufacturedYear(){
        assertTrue(productService.getProductsManufacturedAfterYear(2026).isEmpty());
    }
    @Test
    @DisplayName("SHould return available products greater than given price")
    void shouldReturnAvailableProductsGreaterThanGivenPrice(){
        List<Product> result = productService.getAvailableAndPriceGreaterThan(90000);
        assertTrue(result.get(0).isAvailable());
        assertEquals("phone",result.get(0).getName());
    }
    @Test
    @DisplayName("Should return empty when no products found")
    void shouldReturnEmptyListWhenNoProductsFound(){
        assertTrue(productService.getAvailableAndPriceGreaterThan(200000).isEmpty());
    }
    @Test
    @DisplayName("Should return count of products by category")
    void shouldReturnCountOfProductsByCategory(){
       Map<String,Long> result = productService.countOfProductsInCategory();
       assertEquals(2,result.get("Electronics"));

    }
    @Test
    @DisplayName("should group products by category")
    void shouldGroupProductsByCategory(){
        Map<String,List<Product>> result = productService.groupProductsByCategory();
        assertEquals(2,result.get("Electronics").size());
    }
    @Test
    @DisplayName("Should group products by company")
    void shouldGroupProductsByCompany(){
        Map<String,List<Product>> result = productService.groupProductsByCompany();
        assertEquals(1,result.get("Dell").size());
        assertEquals(1,result.get("Apple").size());

    }
    @Test
    @DisplayName("Should partition the products based on the availability")
    void shouldPartitionProductsBasedOnAvailability(){
        Map<Boolean,List<Product>> result = productService.partitionIntoAvailableAndUnavailable();
        assertEquals(1,result.get(true).size());
        assertEquals(1,result.get(false).size());
    }
    @Test
    @DisplayName("Should return most expensive product")
    void shouldReturnMostExpensiveProduct(){
        Optional<Product> result = productService.getMostExpensiveProduct();
        assertTrue(result.isPresent());
        assertEquals("phone",result.get().getName());
    }
    @Test
    @DisplayName("return empty optional when product do not exists ")
    void shouldReturnEmptyOptionalWhenNoProductExists(){
        ProductService productService1 = new ProductService(new ProductRepository(new ArrayList<>()));
        assertTrue(productService1.getMostExpensiveProduct().isEmpty());
    }
    @Test
    @DisplayName("should Return cheapest product")
    void shouldReturnCheapestProduct(){
        Optional<Product> result = productService.getCheapestProduct();
        assertTrue(result.isPresent());
        assertEquals("Laptop",result.get().getName());
    }
    @Test
    @DisplayName("should create map of product id to product")
    void shouldCreateMapOfProductIdToProduct(){
        Map<Integer,Product> result = productService.mapOfProductIdToProduct();
        assertEquals("phone",result.get(1).getName());
        assertEquals("Laptop",result.get(2).getName());
        assertEquals(2,result.size());
    }
    @Test
    @DisplayName("should return average price per category")
    void shouldReturnAveragePricePerCategory(){
        Map<String,Double> result = productService.averagePriceOfProductsPerCategory();
        assertEquals(95000.0,result.get("Electronics"));
    }
    @Test
    @DisplayName("Should print the names of the products")
    void shouldPrintNamesOfProducts(){
        assertEquals("phone",productService.getNames().get(0));
        assertEquals(2,productService.getNames().size());
    }


}
