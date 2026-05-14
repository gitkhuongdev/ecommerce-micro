package com.ecommerce.app.dto.response;

import com.ecommerce.app.dto.AddressDTO;
import com.ecommerce.app.enums.UserRole;
import lombok.Data;

@Data
public class UserResponse {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role;
    private AddressDTO address;

    public void setId(String s) {
    }
}
