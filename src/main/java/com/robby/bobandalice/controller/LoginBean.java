package com.robby.bobandalice.controller;

import com.robby.bobandalice.core.AuthService;
import jakarta.annotation.ManagedBean;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.bean.SessionScoped;
import jakarta.faces.context.FacesContext;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
@ManagedBean("loginBean")
@SessionScoped
@Data
public class LoginBean implements Serializable {
    
    @Autowired
    private AuthService authService;
    
    private String username;
    private String password;
    private boolean loggedIn = false;
    
    /**
     * Login action
     */
    public String login() {
        if (authService.authenticate(username, password)) {
            loggedIn = true;
            return "products?faces-redirect=true";
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Login Failed", "Invalid username or password"));
            return null;
        }
    }
    
    /**
     * Logout action
     */
    public String logout() {
        loggedIn = false;
        username = null;
        password = null;
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "login?faces-redirect=true";
    }
    
    /**
     * Check if user is logged in
     */
    public boolean isLoggedIn() {
        return loggedIn;
    }
}