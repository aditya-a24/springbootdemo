package com.tek.springbootdemo.service;

import com.tek.springbootdemo.dto.requestdto.ProductRequest;
import com.tek.springbootdemo.dto.responsedto.ProductResponse;
import com.tek.springbootdemo.entity.Product;

import java.util.List;

public interface ProductService {
//    void createProduct(Product product);
    void createProduct(ProductRequest productRequest);

    ProductResponse getProductByName(String name);

    List<ProductResponse> getAllProducts();

    String updateProduct(ProductRequest productRequest, String name);

    String deleteProduct(String name);
}
