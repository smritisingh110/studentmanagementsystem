package com.smriti.demo.dto;

import com.smriti.demo.entity.user.UserRole;
import com.smriti.demo.entity.user.UserStatus;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class UserDTO {
    private Long id;
    
    @NotBlank(message = "Username is required")
    private String username;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
    
    @NotBlank(message = "First name is required")
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    private String lastName;
    
    private String phone;
    private String address;
    
    @NotNull(message = "Role is required")
    private UserRole role;
    
    private UserStatus status;
    
    // Constructors, getters, and setters
    public UserDTO() {}
    
    // Add all getters and setters
}