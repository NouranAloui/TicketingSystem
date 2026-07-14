package com.example.ticketing.entities;
import com.example.ticketing.enums.UserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

/**
 * Maps to public.users.
 * login_name is the natural primary key (varchar, not a generated id),
 * matching the dump exactly — do not switch this to a surrogate Long id.
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor //empty constructor
@AllArgsConstructor
@Builder
@ToString(exclude = "passwordHash") // never log password hashes
@EqualsAndHashCode(of = "loginName")
public class User implements UserDetails {

    @Id
    @Column(name = "login_name", length = 50, nullable = false)
    @NotBlank
    private String loginName;

    @Column(name = "display_name", length = 100, nullable = false)
    @NotBlank
    private String displayName;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private UserRole role;

    @Column(name = "email", length = 255, nullable = false, unique = true)
    @Email
    @NotBlank
    private String email;

    /** BCrypt hash — never expose this field in DTOs or logs. */
    @Column(name = "password_hash", nullable = false, columnDefinition = "text")
    private String passwordHash;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;


    @NotNull
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public @Nullable String getPassword() {
        return passwordHash;
    }

    @NotNull
    @Override
    public String getUsername() {
        return loginName;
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
}
