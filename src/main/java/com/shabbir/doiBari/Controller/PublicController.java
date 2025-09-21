package com.shabbir.doiBari.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.shabbir.doiBari.Entity.Product;
import com.shabbir.doiBari.Service.ProductService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/public")
public class PublicController {
    @Autowired
    private ProductService productService;

    @GetMapping("/health-check")
    public String Check(){
        return "Welcome to the Doi Bari";
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<Product>> getAllProduct(){
       return productService.getAllProduct();
    }

    @GetMapping("/get-product-by-id/{id}")
    public ResponseEntity<Product> getSingleProduct(@PathVariable ObjectId id){
        return productService.getSingleProduct(id);
    }



}
