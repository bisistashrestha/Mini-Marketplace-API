package com.bisista.minimarketplace.service;

import com.bisista.minimarketplace.dto.AddProductDto;
import com.bisista.minimarketplace.dto.ProductDto;

import java.util.List;
import java.util.Map;

public interface ProductService {
    List<ProductDto> getAllProducts();

    ProductDto getProductById(Long id);

    ProductDto createNewProduct(AddProductDto addProductDto);

    ProductDto updateProduct(Long id, AddProductDto addProductDto);

    ProductDto updatePartialProduct(Long id, Map<String, Object> updates);
}
