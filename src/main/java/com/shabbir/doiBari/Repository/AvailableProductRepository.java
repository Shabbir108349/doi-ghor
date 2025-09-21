package com.shabbir.doiBari.Repository;

import com.shabbir.doiBari.Entity.Product;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AvailableProductRepository extends MongoRepository<Product, ObjectId> {
}
