package model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")  // "users" is a reserved word in some databases → good to keep explicit
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor  // Optional but useful
@Builder             // Very convenient for creating objects
public class User implements UserDetails {   // ← Important: implements UserDetails for Spring Security

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Username is required")
    @Column(unique = true, nullable = false, length = 50)
    private String username;

    @NotBlank(message = "Password is required")
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;  // "USER" or "ADMIN"  (default moved to constructor / builder)

    // For better security & flexibility – you can later add more roles
    // @ElementCollection(fetch = FetchType.EAGER)
    // private Set<String> roles = new HashSet<>();

    // ────────────────────────────────────────────────
    // UserDetails interface methods (required by Spring Security)
    // ────────────────────────────────────────────────

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
        // If you later use multiple roles → return roles.stream().map(r -> new SimpleGrantedAuthority("ROLE_" + r)).toList();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    // Helpful constructors for common cases
    public User() {
        this.username = username;
        this.password = password;
        this.role = role != null ? role : "USER";
    }

	public User(Long id, @NotBlank(message = "Username is required") String username,
			@NotBlank(message = "Password is required") String password, String role) {
		super();
		this.id = id;
		this.username = username;
		this.password = password;
		this.role = role;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", username=" + username + ", password=" + password + ", role=" + role + "]";
	}

	public String getEmail() {
		// TODO Auto-generated method stub
		return null;
	}
	
	

    
	
}