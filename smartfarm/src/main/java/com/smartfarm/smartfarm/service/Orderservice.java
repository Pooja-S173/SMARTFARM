package com.smartfarm.smartfarm.service;

//package com.smartfarm.smartfarm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.smartfarm.smartfarm.repository.OrderRepo;
import com.smartfarm.smartfarm.entity.Order;
import java.util.List;

@Service
public class Orderservice {

    @Autowired
    private OrderRepo orderRepository;

    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
