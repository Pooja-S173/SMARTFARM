package com.smartfarm.smartfarm.repository;

//package com.smartfarm.smartfarm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smartfarm.smartfarm.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
