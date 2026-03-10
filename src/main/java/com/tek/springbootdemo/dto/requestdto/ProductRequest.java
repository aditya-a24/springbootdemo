package com.tek.springbootdemo.dto.requestdto;

import lombok.Data;

@Data
public class ProductRequest {

    private String name;
    private Double price;
    private String description;
    private Integer quantity;
    private String category;

}
