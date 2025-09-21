package com.shabbir.doiBari.Controller;

import com.shabbir.doiBari.Entity.Order;
import com.shabbir.doiBari.Repository.OrderRepository;
import com.shabbir.doiBari.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/user/add-order")
    public ResponseEntity<?> addOrder(@RequestBody Order newOrder){
        return orderService.processOrder(newOrder);
    }
}
