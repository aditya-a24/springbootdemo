package com.tek.springbootdemo.controller;

import com.tek.springbootdemo.dto.requestdto.ProductRequest;
import com.tek.springbootdemo.dto.responsedto.ProductResponse;
import com.tek.springbootdemo.entity.Product;
import com.tek.springbootdemo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/product/v1")
@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/createProduct")
    public String createProduct(@RequestBody ProductRequest productRequest){

        productService.createProduct(productRequest);

        return "Product added successfully";
    }

    @GetMapping("/getProduct/{name}")
    public ProductResponse getProductByName(@PathVariable String name){
        return productService.getProductByName(name);
    }

    @GetMapping("/getAllProducts")
    public List<ProductResponse> getAllProducts(){
        return productService.getAllProducts();
    }

    @PutMapping("/updateProduct/{name}")
    public String updateProduct(@RequestBody ProductRequest productRequest, @PathVariable String name){
        return productService.updateProduct(productRequest, name);
    }

    @DeleteMapping("/deleteProduct/{name}")
    public String deleteProduct(@PathVariable String name){
        return productService.deleteProduct(name);
    }


}
