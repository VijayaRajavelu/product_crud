package com.amaz.service;

import com.amaz.entity.ProductEntity;
import com.amaz.pojo.ProductPojo;
import com.amaz.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductRepository productRepository;


    public ProductEntity convertToEntity(ProductPojo pojo){
        //return new ProductEntity(pojo.getProductId(), pojo.getQuantity(), pojo.getRating(), pojo.getPrice(), pojo.getManufacturer(), pojo.getDate());

        ProductEntity entity = new ProductEntity();
        entity.setProductId(pojo.getProductId());
        entity.setName(pojo.getName());
        entity.setQuantity(pojo.getQuantity());
        entity.setAvailability(pojo.getQuantity() > 0);
        entity.setRating(pojo.getRating());
        entity.setPrice(pojo.getPrice());

        entity.setManufacturer(pojo.getManufacturer());
        entity.setDate(pojo.getDate());

        return entity;
    }

    public ProductPojo convertToPojo(ProductEntity entity){
        return new ProductPojo(entity.getProductId(), entity.getName(), entity.getQuantity(), entity.getRating(), entity.getPrice(), entity.getManufacturer(), entity.getDate());
    }

    @Override
    public String addProduct(ProductPojo productPojo) {
        ProductEntity entity = convertToEntity(productPojo);
        if(productRepository.save(entity) !=null) {
            return "product addeded successfully";
        }
        else{
            return "product not added";
        }
    }


    @Override
    public String addMultipleProducts(List<ProductPojo> productPojos) {
        for (ProductPojo pojo : productPojos) {
            ProductEntity entity = convertToEntity(pojo);
            productRepository.save(entity);
        }
        return "All products added successfully";
    }

    @Override
    public List<ProductEntity> getAllProducts() {
        List<ProductEntity> allProducts =  productRepository.findAll();
        return allProducts;
    }

    @Override
    public ProductEntity getProductById(int productId) {
        Optional<ProductEntity> existingProduct = productRepository.findById(productId);
        if(existingProduct.isPresent()){
            return existingProduct.get();
        } else {
            return null;
        }
    }


    @Override
    public void deleteProductById(int productId) {
        ProductEntity productById = getProductById(productId);
        productRepository.deleteById(productById.getProductId());
    }

    @Override
    public void updateProductById(int productId, ProductEntity entity) {
        ProductEntity existingProduct = getProductById(productId);
        existingProduct.setProductId(entity.getProductId());
        existingProduct.setName(entity.getName());
        existingProduct.setQuantity(entity.getQuantity());
        existingProduct.setAvailability(entity.getQuantity() > 0);
        existingProduct.setRating(entity.getRating());
        existingProduct.setPrice(entity.getPrice());
        existingProduct.setManufacturer(entity.getManufacturer());
        existingProduct.setDate(entity.getDate());

        productRepository.save(existingProduct);

    }
}
