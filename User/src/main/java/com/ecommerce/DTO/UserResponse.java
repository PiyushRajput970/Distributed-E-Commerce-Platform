package com.ecommerce.DTO;

import com.ecommerce.Entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private String id;
    private String firstName;
    private String lastname;
    private String email;
    private String mobile;
    private UserRole role;
    private AddressResponse address;
}
