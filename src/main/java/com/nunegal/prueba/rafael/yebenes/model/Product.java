package com.nunegal.prueba.rafael.yebenes.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Product {

    private int id;
    private String name;
    private double price;
    private boolean availability;

    public Product(int id, String name, double price, boolean availability) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.availability = availability;
    }

    public Product() {
    }


}
