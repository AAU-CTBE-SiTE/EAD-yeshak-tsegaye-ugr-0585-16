package com.site.reporting_service.service;

import com.site.reporting_service.model.Order;
import com.site.reporting_service.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ReportingService {

    private final OrderRepository orderRepository;

    public ReportingService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Map<String, Object> getOverview() {
        List<Order> orders = orderRepository.findAll();
        long totalOrders = orders.size();
        long totalUnits = orders.stream().mapToLong(
                order -> order.getQuantity() == null ? 0L : order.getQuantity()).sum();
        BigDecimal totalSales = orders.stream().map(this::calculateOrderValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> report = new LinkedHashMap<>();
        report.put("totalOrders", totalOrders);
        report.put("totalUnits", totalUnits);
        report.put("totalSales", totalSales);
        return report;
    }

    public List<Map<String, Object>> getProductReport() {
        return orderRepository.findAll().stream()
                .collect(Collectors.groupingBy(
                        order -> order.getProductName() == null
                                ? "Unknown" : order.getProductName()))
                .entrySet().stream()
                .map(entry -> {
                    List<Order> orders = entry.getValue();
                    long units = orders.stream().mapToLong(
                            order -> order.getQuantity() == null ? 0L : order.getQuantity()).sum();
                    BigDecimal sales = orders.stream().map(this::calculateOrderValue)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    Map<String, Object> result = new LinkedHashMap<>();
                    result.put("productName", entry.getKey());
                    result.put("orderCount", orders.size());
                    result.put("totalUnits", units);
                    result.put("totalSales", sales);
                    return result;
                }).toList();
    }

    public Map<String, Object> getCustomerReport(String customerId) {
        List<Order> orders = orderRepository.findByCustomerId(customerId);
        long units = orders.stream().mapToLong(
                order -> order.getQuantity() == null ? 0L : order.getQuantity()).sum();
        BigDecimal sales = orders.stream().map(this::calculateOrderValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        Map<String, Object> report = new LinkedHashMap<>();
        report.put("customerId", customerId);
        report.put("totalOrders", orders.size());
        report.put("totalUnits", units);
        report.put("totalSales", sales);
        report.put("orders", orders);
        return report;
    }

    private BigDecimal calculateOrderValue(Order order) {
        if (order.getQuantity() == null || order.getPrice() == null) {
            return BigDecimal.ZERO;
        }
        return order.getPrice().multiply(BigDecimal.valueOf(order.getQuantity()));
    }
}
