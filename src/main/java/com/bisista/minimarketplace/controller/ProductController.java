package com.bisista.minimarketplace.controller;

import com.bisista.minimarketplace.dto.AddProductDto;
import com.bisista.minimarketplace.dto.ProductDto;
import com.bisista.minimarketplace.entity.Product;
import com.bisista.minimarketplace.entity.User;
import com.bisista.minimarketplace.service.ProductService;
import com.bisista.minimarketplace.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final UserService userService;

    @GetMapping("/all/{email}")
    public ResponseEntity<List<ProductDto>> getAllProducts(@PathVariable String email,
                                                           @RequestHeader("Authorization")
                                                           String token){
        User user = userService.getUserByEmail(email);
        System.out.println(user.getToken());
        if (user.getToken()==null || !user.getToken().equals(token)) {
            throw new RuntimeException("User Session time out!");
        }
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PostMapping("/addproducts")
    public ResponseEntity<ProductDto> createNewProduct(@RequestBody AddProductDto addProductDto) {
        return ResponseEntity.ok(productService.createNewProduct(addProductDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(@RequestBody AddProductDto addProductDto,
                                                    @PathVariable Long id) {
        return ResponseEntity.ok(productService.updateProduct(id,addProductDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductDto> updatePartialProduct(@RequestBody Map<String, Object> updates,
                                                           @PathVariable Long id) {
        return ResponseEntity.ok(productService.updatePartialProduct(id,updates));
    }

}
