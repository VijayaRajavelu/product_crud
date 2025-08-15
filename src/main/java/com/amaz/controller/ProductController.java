package com.amaz.controller;

import com.amaz.entity.ProductEntity;
import com.amaz.pojo.ProductPojo;
import com.amaz.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    //@PostMapping("/add")
    @RequestMapping(value="/add", method = RequestMethod.POST)
    public String addProduct(@RequestBody ProductPojo pojo){
        return productService.addProduct(pojo);
    }


    @PostMapping("/many")
    public String addMultipleProducts(@RequestBody List<ProductPojo> productList) {
        return productService.addMultipleProducts(productList);
    }


    @GetMapping("/getProducts")
    public List<ProductEntity> getAllProducts(){
        return productService.getAllProducts();
    }


    @GetMapping("/getProduct/{id}")
    public ProductEntity findProduct(@PathVariable int id){
        return productService.getProductById(id);
    }


    @PutMapping("/updateProduct/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestBody ProductEntity productEntity) {
        productService.updateProductById(id, productEntity);
        return ResponseEntity.ok("Product updated successfully");
    }


    @DeleteMapping("/deleteProduct/{id}")
    public String deleteProduct(@PathVariable int id){
        ProductEntity product = findProduct(id);
        productService.deleteProductById(product.getProductId());
        return "product deleted successfully";
    }


}
