package com.bisista.minimarketplace.service.impl;

import com.bisista.minimarketplace.dto.AddProductDto;
import com.bisista.minimarketplace.dto.ProductDto;
import com.bisista.minimarketplace.dto.UserDto;
import com.bisista.minimarketplace.entity.Product;
import com.bisista.minimarketplace.entity.User;
import com.bisista.minimarketplace.repository.ProductRepository;
import com.bisista.minimarketplace.repository.UserRepository;
import com.bisista.minimarketplace.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<ProductDto> getAllProducts() {
        List<Product> products =productRepository.findAll();
        return products.stream()
                .map(product -> modelMapper.map(product, ProductDto.class)).toList();
    }

    @Override
    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found with id: "+id));
        return modelMapper.map(product, ProductDto.class);
    }

    @Override
    public ProductDto createNewProduct(AddProductDto addProductDto) {
        Product newProduct = modelMapper.map(addProductDto, Product.class);
        Product product = productRepository.save(newProduct);
        return modelMapper.map(product, ProductDto.class);
    }

    @Override
    public ProductDto updateProduct(Long id, AddProductDto addProductDto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Product doesnt exist with id: "+id));
        modelMapper.map(addProductDto, product);
    product=productRepository.save(product);
    return modelMapper.map(product, ProductDto.class);
    }

    @Override
    public ProductDto updatePartialProduct(Long id, Map<String, Object> updates) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product does not exist with id: "+id
                ));
        updates.forEach((field, value) -> {
            switch(field) {
                case "name": {
                    product.setName((String) value);
                    break;
                }
                case "price": {
                    product.setPrice((Long) value);
                    break;
                }
                case "stock": {
                    product.setStock((Long) value);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Field is not supported.");
                }
            }
        });
        Product savedProduct= productRepository.save(product);
        return modelMapper.map(savedProduct, ProductDto.class);
    }
}
