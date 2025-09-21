package com.shabbir.doiBari.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.shabbir.doiBari.Entity.Product;
import com.shabbir.doiBari.Repository.AvailableProductRepository;
import com.shabbir.doiBari.Utils.CloudinaryInit;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@Slf4j
public class ProductService {
    @Autowired
    private AvailableProductRepository productRepository;
    @Autowired
    CloudinaryInit cloudinaryInit;

    //Admin related service
    public ResponseEntity<?> addProduct(MultipartFile file,String newProduct){
        try {
            String filename = file.getOriginalFilename();
            Product getProduct = StringToJson(newProduct);
            Map<String, String> imageDetails = addImage(file);
            getProduct.setImageUrl(imageDetails.get("imageUrl"));
            getProduct.setImagePublicId(imageDetails.get("imagePublicId"));
            getProduct.setAvailable(true);
            productRepository.save(getProduct);
            return new ResponseEntity<>(HttpStatus.CREATED);
        }catch (Exception e){
            log.error(e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<Product>> getAllProduct(){
        try{
            return new ResponseEntity<>(productRepository.findAll(),HttpStatus.OK);
        }catch (Exception e){
            log.info("Exception on getAllProduct {}",e.getLocalizedMessage());
            return new ResponseEntity<>(null,HttpStatus.NO_CONTENT);
        }
    }

    //Admin related service
    public ResponseEntity<?> deleteProduct(ObjectId id) {
            Product productInDb = productRepository.findById(id).orElse(null);
            if(productInDb != null){
                String imageUrl = productInDb.getImageUrl();
                String imagePublicId = productInDb.getImagePublicId();
                Map<Object,Object> map = new HashMap<>();
                map.put("folder","doiGhor");
                try{
                    cloudinaryInit.cloudinary().uploader().destroy(imagePublicId,map);
                    productRepository.deleteById(id);
                }catch (Exception e){
                    log.error(e.getLocalizedMessage());
                }

                return new ResponseEntity<>(HttpStatus.OK);
            }else{
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }

    }

    public ResponseEntity<Product> getSingleProduct(ObjectId id) {
        return new ResponseEntity<>(Objects.requireNonNull(productRepository.findById(id).orElse(null)),HttpStatus.OK);
    }


    public Map<String, String> addImage(MultipartFile file) throws IOException {
        Map<Object,Object> map = new HashMap<>();
        map.put("folder","doiGhor");
        map.put("public_id",file.getOriginalFilename());
        Map upload = cloudinaryInit.cloudinary().uploader().upload(file.getBytes(), map);
        String url = upload.get("url").toString();
        Map<String,String> imageDetails = new HashMap<>();
        String format = upload.get("format").toString();
        String publicId = upload.get("public_id").toString();
        imageDetails.put("imageUrl",url);
        imageDetails.put("imagePublicId",publicId);
        imageDetails.put("imageFormat",format);
        return imageDetails;
    }

    public Product StringToJson(String newProduct) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(newProduct, Product.class);
    }

}
