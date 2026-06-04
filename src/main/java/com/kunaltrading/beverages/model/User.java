package com.kunaltrading.beverages.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
// UserDetails = Spring Security interface, tells Security how to read our User
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)  // email is our username
    private String email;

    @Column(nullable = false)
    private String password;               // will be BCrypt hashed

    private String businessName;           // wholesale buyer's business

    private String phone;

    @Enumerated(EnumType.STRING)
    private Role role;

    public enum Role {
        ADMIN, BUYER
    }

    // --- UserDetails methods Spring Security needs ---

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Converts our Role enum to Spring Security's format
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public String getUsername() {
        return email;  // We use email as the unique identifier
    }

    @Override
    public boolean isAccountNonExpired()    { return true; }

    @Override
    public boolean isAccountNonLocked()     { return true; }

    @Override
    public boolean isCredentialsNonExpired(){ return true; }

    @Override
    public boolean isEnabled()              { return true; }
}
