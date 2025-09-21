package com.shabbir.doiBari.Entity;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "orders")
public class Order {
    @Id
    private ObjectId id;
    private String username;
    private String phone;
    private String productTitle;
    private int productWeight;
    private int totalPrice;
    private String address;
    private String tnxId;
    private boolean isOrderCompleted;

}
