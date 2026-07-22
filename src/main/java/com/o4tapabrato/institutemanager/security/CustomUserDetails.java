package com.o4tapabrato.institutemanager.security;

import com.o4tapabrato.institutemanager.entity.enums.UserStatus;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;

public class CustomUserDetails implements UserDetails {
    private final String username;
    private final String password;
    private final UserStatus status;
    private final boolean verified;
    private final Collection<? extends GrantedAuthority> authorities;

    public CustomUserDetails(String username, String password, UserStatus status, boolean verified, Collection<? extends GrantedAuthority> authorities) {
        this.username = username;
        this.password = password;
        this.status = status;
        this.verified = verified;
        this.authorities = authorities;
    }

    public UserStatus getStatus() {
        return status;
    }

    public boolean isVerified() {
        return verified;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() {
        return this.status == UserStatus.VERIFIED;
    }
}

