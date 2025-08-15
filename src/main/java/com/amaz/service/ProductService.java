package com.amaz.service;

import com.amaz.entity.ProductEntity;
import com.amaz.pojo.ProductPojo;

import java.util.List;

public interface ProductService {

    public String addProduct(ProductPojo productPojo);

    public String addMultipleProducts(List<ProductPojo> productPojos);

    public List<ProductEntity> getAllProducts();

    public ProductEntity getProductById(int productId);

    public void deleteProductById(int productId);

    public void updateProductById(int productId, ProductEntity productEntity);

}
