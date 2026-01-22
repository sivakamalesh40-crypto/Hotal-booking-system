package com.hotelbooking.service;

import com.hotelbooking.dto.UserDTO;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    void register(UserDTO userDTO);
}