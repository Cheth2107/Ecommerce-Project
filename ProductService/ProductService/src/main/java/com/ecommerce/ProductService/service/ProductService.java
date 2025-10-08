package com.ecommerce.ProductService.service;

import com.ecommerce.ProductService.dto.ProductRequest;
import com.ecommerce.ProductService.dto.ProductResponse;
import com.ecommerce.ProductService.exception.BusinessException;
import com.ecommerce.ProductService.exception.ResourceNotFoundException;
import com.ecommerce.ProductService.model.Product;
import com.ecommerce.ProductService.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getall()
    {
        return productRepository.findAll();
    }

    public void reduceQuantity(String productName, int quantity) {
        Product product = productRepository.findByProductName(productName)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        if (product.getQuantity() < quantity) {
            throw new BusinessException("Product quantity less than requested quantity");
        }
        product.setQuantity(product.getQuantity() - quantity);
        productRepository.save(product);
    }

    public void increaseQuantity(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product Not found"));

        product.setQuantity(product.getQuantity() + quantity);
        productRepository.save(product);
    }

    public List<ProductResponse> getAllProducts(){
        return productRepository.findAll()
                .stream()
                .map(product -> ProductResponse.builder()
                        .productId(product.getProductId())
                        .productName(product.getProductName())
                        .productPrice(product.getProductPrice())
                        .quantity(product.getQuantity())
                        .available(product.isAvailable())
                        .build())
                .collect(Collectors.toList());
    }

    public ProductResponse addProduct(ProductRequest productRequest) {
        Product product = new Product();
        product.setProductName(productRequest.getProductName());
        product.setProductPrice(productRequest.getProductPrice());
        product.setQuantity(productRequest.getQuantity());

        Product savedProduct = productRepository.save(product);

        return ProductResponse.builder()
                .productId(savedProduct.getProductId())
                .productName(savedProduct.getProductName())
                .productPrice(savedProduct.getProductPrice())
                .quantity(savedProduct.getQuantity())
                .available(savedProduct.isAvailable())
                .build();
    }
    public ProductResponse getProductByName(String productName) {
        Product product = productRepository.findByProductName(productName)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with name: " + productName));

        if (product.getQuantity() <= 0) {
            throw new BusinessException("Product is out of stock");
        }

        return ProductResponse.builder()
                .productId(product.getProductId())
                .productName(product.getProductName())
                .productPrice(product.getProductPrice())
                .quantity(product.getQuantity())
                .build();
    }


}
