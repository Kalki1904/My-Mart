package com.Mart.demo.model.dto;

import lombok.Data;



public record UserAuth(
    String email,
    String password
    ){}
