package org.example.security;

import org.example.entity.SysAdmin;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.Collections;

public class AdminUserDetails implements UserDetails {

    private final SysAdmin admin;

    public AdminUserDetails(SysAdmin admin) {
        this.admin = admin;
    }

    public SysAdmin getAdmin() {
        return admin;
    }

    public Long getAdminId() {
        return admin.getId();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN"));
    }

    @Override
    public String getPassword() {
        return admin.getPassword();
    }

    @Override
    public String getUsername() {
        return admin.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() {
        return admin.getStatus() != null && admin.getStatus() == 1;
    }
}
