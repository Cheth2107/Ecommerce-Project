package com.ecommerce.ProductService.controller;

import com.ecommerce.ProductService.dto.ProductRequest;
import com.ecommerce.ProductService.dto.ProductResponse;
import com.ecommerce.ProductService.model.Product;
import com.ecommerce.ProductService.repository.ProductRepository;
import com.ecommerce.ProductService.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ProductRepository productRepository;

    @GetMapping
    public List<Product> getAll()
    {
        return productService.getall();
    }

    @GetMapping("/product-name/{name}")
   public ResponseEntity<ProductResponse> getProductByName(@PathVariable String name){
        Product product = productRepository.findByProductName(name)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        System.out.println(product.getProductName());
        return ResponseEntity.ok(ProductResponse.builder()
                .productId(Long.valueOf(String.valueOf(product.getProductId())))
                .productName(product.getProductName())
                .productPrice(product.getProductPrice())
                .quantity(product.getQuantity())
                .available(product.getQuantity() > 0)
                .build());
    }


    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest productRequest) {
        return ResponseEntity.ok(productService.addProduct(productRequest));
    }

    @PutMapping("/reduce-quantity")
    public ResponseEntity<String> reduceQuantity(
            @RequestParam String productName,
            @RequestParam int quantity){
        productService.reduceQuantity(productName, quantity);
        return ResponseEntity.ok().body("Product has been reduced");
    }

    @PutMapping("/increase-quantity")
    public ResponseEntity<String> increaseQuantity(
            @RequestParam Long productId,
            @RequestParam int quantity){
        productService.increaseQuantity(productId, quantity);
        return ResponseEntity.ok().body("Quantity has been increased");
    }
}
