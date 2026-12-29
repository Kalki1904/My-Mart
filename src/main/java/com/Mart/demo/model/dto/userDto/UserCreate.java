package com.Mart.demo.model.dto.userDto;

public record UserCreate(
        String name,
        String email,
        String address,
        String password,
        int phone
) {
}
