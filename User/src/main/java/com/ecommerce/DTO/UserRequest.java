package com.ecommerce.DTO;

import com.ecommerce.DTO.AddressResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

    private String firstName;
    private String lastname;
    private String email;
    private String mobile;
    private AddressResponse address;
}
