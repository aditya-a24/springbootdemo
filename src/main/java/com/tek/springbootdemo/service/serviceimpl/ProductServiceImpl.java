package com.tek.springbootdemo.service.serviceimpl;

import com.tek.springbootdemo.dto.requestdto.ProductRequest;
import com.tek.springbootdemo.dto.responsedto.ProductResponse;
import com.tek.springbootdemo.entity.Product;
import com.tek.springbootdemo.entity.ProductQC;
import com.tek.springbootdemo.repository.ProductQCRepository;
import com.tek.springbootdemo.repository.ProductRepository;
import com.tek.springbootdemo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductQCRepository productQCRepository;

    @Override
    public void createProduct(ProductRequest productRequest) {
        Product product = new Product();
//        product.setName(productRequest.getName());
//        product.setPrice(productRequest.getPrice());
//        product.setDescription(productRequest.getDescription());
        BeanUtils.copyProperties(productRequest,product);
        productRepository.save(product);

        ProductQC productQC= new ProductQC();
//        productQC.setQuantity(productRequest.getQuantity());
//        productQC.setCategory(productRequest.getCategory());
        BeanUtils.copyProperties(productRequest,productQC);

        productQC.setProductId(product.getId());
        productQCRepository.save(productQC);
    }

    public ProductResponse getProductByName(String name){

        Product product = productRepository.findProductByName(name).orElseThrow(() -> new RuntimeException("Product not found"));
//        ProductQC productQC = productQCRepository.findById(product.getId()).orElseThrow(() -> new RuntimeException("Product QC not found"));

        ProductResponse productResponse = new ProductResponse();

//        productResponse.setName(product.getName());
//        productResponse.setPrice(product.getPrice());

        BeanUtils.copyProperties(product, productResponse);
        return productResponse;
    }


    public List<ProductResponse> getAllProducts(){
        List<Product> products = productRepository.findAll();

        List<ProductResponse> productResponses = new ArrayList<>();

        for(Product p : products){
            ProductResponse productResponse = new ProductResponse();
            BeanUtils.copyProperties(p, productResponse);
            productResponses.add(productResponse);
        }
        return productResponses;
    }


    public String updateProduct(ProductRequest productRequest, String name){
        Product product = productRepository.findProductByName(name).orElseThrow(() -> new RuntimeException("Product not found"));

//        product.setName(productRequest.getName());
//        product.setPrice(productRequest.getPrice());
//        product.setDescription(productRequest.getDescription());
        BeanUtils.copyProperties(productRequest, product);
        productRepository.save(product);
        return "Product updated successfully";
    }

    public String deleteProduct(String name){
        Product product = productRepository.findProductByName(name).orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.delete(product);
        return "Product deleted successfully";
    }
}
