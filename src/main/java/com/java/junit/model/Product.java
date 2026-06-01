package com.java.junit.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private int id;
    private String name;
    private int maxRetailPrice;
    private int dicountPercentage;
    private boolean isAvailable;
    private String company;
    private String category;
    private int manufacturedYear;
    private double rating;

}
