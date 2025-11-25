package com.spring.smartshop.dto.response;

import com.spring.smartshop.enums.CustomerTier;
import com.spring.smartshop.enums.UserRole;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientResponseDTO {

    private Long id;
    private String name;
    private String email;
    private CustomerTier tier;
    private String username;
    private UserRole role;
}
