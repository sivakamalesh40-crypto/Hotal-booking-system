package serviceimpl;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import model.User;              // ✅ YOUR ENTITY
import repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        // Fetch user from DB
        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + email);
        }

        // Convert Entity User → Spring Security UserDetails
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),          // ✅ works
                user.getPassword(),
                Collections.singleton(    // ✅ works
                        new SimpleGrantedAuthority("ROLE_" + user.getRole()) // ✅ works
                )
        );
    }
}
