package com.shabbir.doiBari.Service;

import com.shabbir.doiBari.Entity.Order;
import com.shabbir.doiBari.Entity.User;
import com.shabbir.doiBari.Repository.CustomQuery;
import com.shabbir.doiBari.Repository.OrderRepository;
import com.shabbir.doiBari.Repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CustomQuery customQuery;
    @Autowired
    private UserRepository userRepository;

    public ResponseEntity<?> processOrder(Order newOrder){
        try{
            newOrder.setOrderCompleted(false);
            orderRepository.save(newOrder);
            User user = User.builder().username(newOrder.getUsername()).phone(newOrder.getPhone()).build();
            addUser(user);
            return new ResponseEntity<>(HttpStatus.OK);
        }catch (Exception e){
            log.error("Exception on Process order: {}" ,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    public void addUser(User newUser){
        User userInDb = userRepository.findByUsername(newUser.getUsername());
        if(userInDb == null){
            userRepository.save(newUser);
        }
    }


    public List<Order> completedOrder(){
        return customQuery.getSuccessfulOrder();
    }


}
