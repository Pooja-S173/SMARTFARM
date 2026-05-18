package com.smartfarm.smartfarm.repository;

//package com.smartfarm.smartfarm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smartfarm.smartfarm.entity.Order;

public interface OrderRepo extends JpaRepository<Order, Long> {
}
