package com.cg.genai.hhccapplication.dto;

import java.util.Set;
import com.cg.genai.hhccapplication.entity.Role;

public class AuthResponse {
    private String token;
    private Set<Role> roles;

    public AuthResponse(String token, Set<Role> roles) {
        this.token = token;
        this.roles = roles;
    }

    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }
    public Set<Role> getRoles() {
        return roles;
    }
    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}