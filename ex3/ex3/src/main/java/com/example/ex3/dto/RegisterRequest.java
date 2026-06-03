package com.example.ex3.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    @NotBlank(message = "Số điện thoại không được để trống")
    private String phone;

    @Email(message = "Email không đúng định dạng")
    @NotBlank(message = "Email không được để trống")
    private String email;

    @NotBlank(message = "Mật khẩu không được để trống")
    private String password;

    /**
     * ROLE_CUSTOMER
     * ROLE_STAFF
     * ROLE_ADMIN
     */
    private String role;
}
