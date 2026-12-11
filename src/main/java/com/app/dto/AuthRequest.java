package com.app.dto;
import jakarta.validation.constraints.NotBlank;
public class AuthRequest {
    @NotBlank private String login;
    @NotBlank private String password;
    public String getLogin() { return login; }
    public void setLogin(String l) { this.login = l; }
    public String getPassword() { return password; }
    public void setPassword(String p) { this.password = p; }
}
