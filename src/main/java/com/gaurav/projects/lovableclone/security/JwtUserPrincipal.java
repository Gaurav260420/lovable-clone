package com.gaurav.projects.lovableclone.security;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JwtUserPrincipal {
    Long userId;
    String username;
    List<GrantedAuthority> authorities;
}
