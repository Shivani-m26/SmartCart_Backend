package com.shivani.ecomsite.controller;


import com.shivani.ecomsite.model.Product;
import com.shivani.ecomsite.service.ProductService;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {


    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts(){
        return new ResponseEntity<>( service.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id){
        Product product=service.getProductById(id);
        if(product.getId()>0){

            return new ResponseEntity<>(product,HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product,@RequestPart MultipartFile imageFile)  {
        Product savedProduct= null;
        try {
            savedProduct = service.addProduct(product,imageFile);
            return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);

        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);

        }

    }
    @GetMapping("product/{productId}/image")
    public ResponseEntity<byte[]> getImageById(@PathVariable int productId){
        Product product=service.getProductById(productId);
        if(product.getId()>0){
            return new ResponseEntity<>(product.getImageData(),HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }
    @PutMapping("product/{id}")

    public ResponseEntity<String> updateProduct(@PathVariable Integer id,@RequestPart Product product,@RequestPart MultipartFile imageFile){
        Product updatedProduct=null;
        try{
            updatedProduct=service.update(product,imageFile);
            return new ResponseEntity<>("updated",HttpStatus.OK);
        }
         catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @DeleteMapping("product/{id}")
    public ResponseEntity<String> deleteproduct(@PathVariable Integer id){
        Product product=service.getProductById(id);
        if(product!=null){
            service.deleteById(id);
            return new ResponseEntity<>("deleted",HttpStatus.OK);

        }else{
            return new ResponseEntity<>("not deleted",HttpStatus.NOT_FOUND);

        }
    }

    @GetMapping("products/search")
    public ResponseEntity<List<Product>> searchproduct(@RequestParam  String keyword){
        List<Product> prods=service.searchProduct(keyword);
        System.out.println("searching by"+keyword);
        return new ResponseEntity<>(prods,HttpStatus.OK);
    }


}
