package com.Mart.demo.model.dto.productDto;

import java.math.BigDecimal;
import java.util.Date;

public record ProductCreate(
         String name,
        String brand,
        String description,
        BigDecimal price,
        String Category,
        Date releaseDate,
        boolean productAvailable,
        Integer stockQuantity,
        String imagename,
        String imageType,
        byte[] image
        )
{}
