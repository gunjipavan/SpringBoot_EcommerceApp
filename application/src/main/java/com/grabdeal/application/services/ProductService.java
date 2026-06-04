package com.grabdeal.application.services;

import com.grabdeal.application.dto.ProductRequest;
import com.grabdeal.application.dto.ProductResponse;
import com.grabdeal.application.models.Product;
import com.grabdeal.application.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public void createProduct(ProductRequest productRequest){
        Product product= new Product();
        mapProductRequestToProductModel(product, productRequest);
        productRepository.save(product);
    }

    public boolean updateProductInfo(String productID, ProductRequest productRequest) {

       return productRepository.findById(Long.valueOf(productID))
                .map(existingProduct -> {
                    mapProductRequestToProductModel(existingProduct, productRequest);
                    return true;
                }).orElse(false);
    }

    public List<ProductResponse> getProducts(){
        return productRepository.findAll()
                .stream()
                .map(this::mapProductModelToProductResponse)
                .collect(Collectors.toList());

    }

    public Optional<ProductResponse> getProduct(String productId){
        return productRepository.findById(Long.valueOf(productId))
                .map(this::mapProductModelToProductResponse);
    }

    public boolean deleteProduct(String id){
        //productRepository.deleteById(Long.valueOf(id));
        productRepository.findById(Long.valueOf(id))
                .map(product -> {
                    product.setActive(false);
                    productRepository.save(product);
                    return true;
                }).orElse(false);

    }

    private void mapProductRequestToProductModel(Product product, ProductRequest productRequest) {
        product.setCategory(productRequest.getCategory());
        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());
        product.setDescription(productRequest.getDescription());
        product.setQuantity(productRequest.getQuantity());
        product.setImageURL(productRequest.getImageURL());
    }

    public ProductResponse mapProductModelToProductResponse(Product product){
     ProductResponse productResponse= new ProductResponse();
     productResponse.setId(String.valueOf(product.getId()));
     productResponse.setCategory(product.getCategory());
     productResponse.setDescription(product.getDescription());
     productResponse.setName(product.getName());
     productResponse.setActive(product.getActive());
     productResponse.setPrice(String.valueOf(product.getPrice()));
     productResponse.setQuantity(String.valueOf(product.getQuantity()));
     productResponse.setImageURL(product.getImageURL());
     productResponse.setCreatedDTM(String.valueOf(product.getCreatedDTM()));
     productResponse.setUpdatedDTM(String.valueOf(product.getUpdatedDTM()));
    return productResponse;
    }
}
