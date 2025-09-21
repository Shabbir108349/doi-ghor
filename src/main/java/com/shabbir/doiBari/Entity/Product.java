package com.shabbir.doiBari.Entity;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Document(collection = "products")
@Data
public class Product {
    @Id
    private ObjectId id;
    private String title;
    private String shortDescription;
    private int price;
    private int weight;
    private int stockQuantity;
    private String longDetails;
    private String shippingDurationHours;
    private int discount;
    private Map<String,String> ingredients = new HashMap<>();
    private Map<String,String> nutrition = new HashMap<>();
    private boolean isAvailable;

    private String imageUrl;
    private String imagePublicId;



}
