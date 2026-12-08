package com.esu.eldercare.auth;

import jakarta.validation.constraints.*;
import lombok.Data;

/** Request body for POST /api/auth/register */
@Data
public class RegisterRequest {
    @NotBlank @Size(min = 3, max = 60)  private String username;
    @NotBlank @Email                    private String email;
    @NotBlank @Size(min = 6)            private String password;
    @NotBlank @Size(max = 120)          private String fullName;
    @NotNull                            private com.esu.eldercare.user.Role role;
}
