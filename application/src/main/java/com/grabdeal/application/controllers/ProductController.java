package com.grabdeal.application.controllers;

import com.grabdeal.application.dto.ProductRequest;
import com.grabdeal.application.dto.ProductResponse;
import com.grabdeal.application.models.Product;
import com.grabdeal.application.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    @PostMapping("/createproduct")
    public ResponseEntity<List<ProductResponse>> createProduct(@RequestBody ProductRequest productRequest){
        productService.createProduct(productRequest);
        return new ResponseEntity<>(productService.getProducts(), HttpStatus.CREATED);
    }

    @PutMapping("/updateproduct/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable String id, @RequestBody ProductRequest productRequest){
        boolean flag= productService.updateProductInfo(id, productRequest);
        if(!flag)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok("Updated Product successfully");
    }

    @GetMapping("/getProducts")
    public ResponseEntity<List<ProductResponse>> fetchProducts(){
        return ResponseEntity.ok(productService.getProducts()) ;
    }

    @GetMapping("/getProduct{id}")
    public ResponseEntity<ProductResponse> fetchProduct(@PathVariable String id){
        return productService.getProduct(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String id){
        return productService.deleteProduct(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping()
    public ResponseEntity<List<ProductResponse>> searchProducts(@RequestParam String keyword){

        return null;
    }


}
