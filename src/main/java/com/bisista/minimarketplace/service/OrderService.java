package com.bisista.minimarketplace.service;

import com.bisista.minimarketplace.dto.OrderDto;
import com.bisista.minimarketplace.dto.ProductDto;
import com.bisista.minimarketplace.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrderService {

    List<OrderDto> getAllOrders(Long uid);

    OrderDto placeNewOrder(User user, ProductDto product);
}
