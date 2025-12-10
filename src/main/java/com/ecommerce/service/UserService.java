package com.ecommerce.service;

import com.ecommerce.model.User;
import java.util.Optional;

public interface UserService {
    User registerUser(User user);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
