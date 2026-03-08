package com.bisista.minimarketplace.controller;

import com.bisista.minimarketplace.dto.OrderDto;
import com.bisista.minimarketplace.dto.PlaceOrderDto;
import com.bisista.minimarketplace.dto.ProductDto;
import com.bisista.minimarketplace.entity.Product;
import com.bisista.minimarketplace.entity.User;
import com.bisista.minimarketplace.service.OrderService;
import com.bisista.minimarketplace.service.ProductService;
import com.bisista.minimarketplace.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final UserService userService;
    private final ProductService productService;
    private final OrderService orderService;

    @GetMapping("/all")
    public ResponseEntity<List<OrderDto>> getAllOrders(@RequestHeader("Authorization")
                                                       String token) {
        User user = userService.getByToken(token);
        return ResponseEntity.ok(orderService.getAllOrders(user.getUid()));
    }

    @PostMapping("/place")
    public ResponseEntity<OrderDto> placeNewOrder(@RequestHeader("Authorization")
                                                      String token,
                                                  @RequestBody PlaceOrderDto placeOrderDto) {
        User user = userService.getByToken(token);
        ProductDto product= productService.getProductById(placeOrderDto.getPid());
        return ResponseEntity.ok(orderService.placeNewOrder(user, product));
    }

}
