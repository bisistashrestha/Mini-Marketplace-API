package com.bisista.minimarketplace.service.impl;

import com.bisista.minimarketplace.dto.OrderDto;
import com.bisista.minimarketplace.dto.OrderingDto;
import com.bisista.minimarketplace.dto.ProductDto;
import com.bisista.minimarketplace.dto.UserDto;
import com.bisista.minimarketplace.entity.Order;
import com.bisista.minimarketplace.entity.Product;
import com.bisista.minimarketplace.entity.User;
import com.bisista.minimarketplace.repository.OrderRepository;
import com.bisista.minimarketplace.repository.UserRepository;
import com.bisista.minimarketplace.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<OrderDto> getAllOrders(Long uid) {
        return orderRepository.getAllOrders(uid);
    }

    @Override
    public OrderDto placeNewOrder(User user, ProductDto cproduct) {
        Product product = modelMapper.map(cproduct,Product.class);
        OrderingDto newOrder = new OrderingDto(user.getUid(),product.getPid());
        Order order = modelMapper.map(newOrder,Order.class);
        Order fOrder= orderRepository.save(order);
        return modelMapper.map(fOrder, OrderDto.class);
    }
}
