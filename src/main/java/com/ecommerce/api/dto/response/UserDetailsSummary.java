package com.ecommerce.api.dto.response;

import com.ecommerce.api.model.enums.Role;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.ecommerce.api.model.User}
 */
@Value
public class UserDetailsSummary{
    Long id;
    String email;
    Role role;
}