package com.ecommerce.Products.service;

import com.ecommerce.Products.Entity.Product;
import com.ecommerce.Products.DTO.ProductRequest;
import com.ecommerce.Products.DTO.ProductResponse;
import com.ecommerce.Products.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;


    public ProductResponse createProduct(ProductRequest productRequest) {

        Product product = new Product();
        maptoProduct(productRequest, product);

        return maptoProductResponse(productRepository.save(product));



    }

    private ProductResponse maptoProductResponse(Product savedProduct) {

        ProductResponse pr = new ProductResponse();
        pr.setId(savedProduct.getId());
        pr.setName(savedProduct.getName());
        pr.setDescription(savedProduct.getDescription());
        pr.setPrice(savedProduct.getPrice());
        pr.setStockQuantity(savedProduct.getStockQuantity());
        pr.setCategory(savedProduct.getCategory());
        pr.setImageURL(savedProduct.getImageURL());
        pr.setActive(savedProduct.isActive());
        return pr;
    }

    private void maptoProduct(ProductRequest productRequest, Product product) {
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setStockQuantity(productRequest.getStockQuantity());
        product.setCategory(productRequest.getCategory());
        product.setImageURL(productRequest.getImageURL());
    }

    public Optional<ProductResponse> updateProduct(ProductRequest productRequest, Long id) {

        return productRepository.findById(id).map(existingProduct->{
            maptoProduct(productRequest, existingProduct);
            Product savedProduct = productRepository.save(existingProduct);
            return maptoProductResponse(savedProduct);
        });

    }

    public List<ProductResponse> getAllProducts() {

        return productRepository.findByIsActiveTrue().stream()
                .map(this::maptoProductResponse).collect(Collectors.toList());

    }

    public boolean deleteProduct(Long id){
        return productRepository.findById(id)
                .map(product->{
                    product.setActive(false);
                    productRepository.save(product);
                    return true;
                }).orElse(false);

    }

    public List<ProductResponse> searchProducts(String keyword) {

        return productRepository.searchProduct(keyword).stream()
                .map(this::maptoProductResponse).collect(Collectors.toList());
    }

    public Optional<ProductResponse> getProductById(String id) {

        return productRepository.findByIdAndIsActiveTrue(Long.valueOf(id))
                .map(this::maptoProductResponse);

    }
}
