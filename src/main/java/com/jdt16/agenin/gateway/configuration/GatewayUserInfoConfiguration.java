package com.jdt16.agenin.gateway.configuration;

import com.jdt16.agenin.gateway.dto.entity.OauthDTO;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class GatewayUserInfoConfiguration implements UserDetails {
    private OauthDTO oauthDTO;

    public GatewayUserInfoConfiguration(@NotNull OauthDTO oauthDTO) {
        this.oauthDTO = oauthDTO;
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return oauthDTO
                .getUsersOauthRoles()
                .stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return oauthDTO.getUsersOauthCredentials();
    }

    @Override
    public String getUsername() {
        return oauthDTO.getUsersOauthIDF().toString();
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

