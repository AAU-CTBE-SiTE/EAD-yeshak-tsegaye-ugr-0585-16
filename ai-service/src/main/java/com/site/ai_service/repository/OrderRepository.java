package com.site.ai_service.repository;

import com.site.ai_service.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Retrieve all orders belonging to a customer
    List<Order> findByCustomerId(String customerId);

    // Count orders placed by a customer
    long countByCustomerId(String customerId);

    // Find orders containing a product name
    List<Order> findByProductNameContainingIgnoreCase(
            String productName
    );
}
