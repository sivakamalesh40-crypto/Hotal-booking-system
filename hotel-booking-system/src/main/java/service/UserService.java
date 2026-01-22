package service;

import org.springframework.security.core.userdetails.UserDetailsService;

import dto.UserDTO;

public interface UserService extends UserDetailsService {
    void register(UserDTO userDTO);
}