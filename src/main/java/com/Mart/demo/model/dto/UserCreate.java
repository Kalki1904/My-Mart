package com.Mart.demo.model.dto;

public record UserCreate(
        String name,
        String email,
        String address,
        String password
) {
}
