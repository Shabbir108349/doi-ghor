package com.shabbir.doiBari.Controller;

import com.shabbir.doiBari.Entity.Product;
import com.shabbir.doiBari.Service.ProductService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {
    @Autowired
    private ProductService productService;

    @PostMapping("/add-product")
    public ResponseEntity<?> addProduct(@RequestPart MultipartFile file, @RequestPart String product){
        return productService.addProduct(file,product);
    }
    @DeleteMapping("/delete-product")
    public ResponseEntity<?> deleteProduct(@PathVariable ObjectId id){
            return productService.deleteProduct(id);
    }
}
