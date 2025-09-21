package com.shabbir.doiBari.Repository;

import com.shabbir.doiBari.Entity.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomQuery {
    @Autowired
    private MongoTemplate mongoTemplate;

    public List<Order> getSuccessfulOrder(){
        Query q = new Query();
        q.addCriteria(Criteria.where("isOrderCompleted").is(true));
        return mongoTemplate.findAll(Order.class);
    }
}
