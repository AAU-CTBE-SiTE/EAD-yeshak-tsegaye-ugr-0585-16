package com.site.ai_service.repository;

import com.site.ai_service.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomerId(String customerId);

    long countByCustomerId(String customerId);

    List<Order> findByProductNameContainingIgnoreCase(String productName);

    @Query("select coalesce(sum(o.quantity), 0) from Order o")
    Long sumOrderedUnits();
}
