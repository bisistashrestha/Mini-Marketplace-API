package com.bisista.minimarketplace.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long pid;

    private String name;
    private Long price;
    private Long stock;
}
