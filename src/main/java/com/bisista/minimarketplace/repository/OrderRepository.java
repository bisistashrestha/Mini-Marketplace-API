package com.bisista.minimarketplace.repository;

import com.bisista.minimarketplace.dto.OrderDto;
import com.bisista.minimarketplace.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query(value = "Select * from orders o where o.uid=:uid",nativeQuery = true)
    List<OrderDto> getAllOrders(@Param("uid") Long uid);
}
