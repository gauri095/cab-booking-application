// Corresponding DTO example
package com.gauri.ridesphere.dto;

import com.gauri.ridesphere.entity.User;
import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private User.Role role;
    // no password here!
}