package com.ecommerce.api.dto.response;

import com.ecommerce.api.model.enums.Role;
import lombok.Data;

@Data
public class UserDetailsSummaryDto{
    private Long id;
    private String email;
    private Role role;
}
