package com.ecommerce.OrderService.repository;

import com.ecommerce.OrderService.dto.OrderRequest;
import com.ecommerce.OrderService.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT o FROM Order o WHERE o.customerId = :customerId")
    List<Order> findOrdersByCustomerId(@Param("customerId") Long customerId);


}
