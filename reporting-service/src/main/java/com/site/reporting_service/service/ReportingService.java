package com.site.reporting_service.service;

import com.site.reporting_service.model.Order;
import com.site.reporting_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportingService {

    private final OrderRepository orderRepository;

    public ReportingService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Overall order statistics
    public Map<String, Object> getOverview() {

        List<Order> orders = orderRepository.findAll();

        long totalOrders = orders.size();

        int totalUnits = orders.stream()
                .mapToInt(order -> order.getQuantity() == null
                        ? 0 : order.getQuantity())
                .sum();

        BigDecimal totalSales = orders.stream()
                .map(this::calculateOrderValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> report = new LinkedHashMap<>();

        report.put("totalOrders", totalOrders);
        report.put("totalUnits", totalUnits);
        report.put("totalSales", totalSales);

        return report;
    }

    // Product-wise sales report
    public List<Map<String, Object>> getProductReport() {

        List<Order> orders = orderRepository.findAll();

        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProductName
                ))
                .entrySet()
                .stream()
                .map(entry -> {

                    List<Order> productOrders = entry.getValue();

                    int units = productOrders.stream()
                            .mapToInt(order -> order.getQuantity() == null
                                    ? 0 : order.getQuantity())
                            .sum();

                    BigDecimal sales = productOrders.stream()
                            .map(this::calculateOrderValue)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    Map<String, Object> result = new LinkedHashMap<>();

                    result.put("productName", entry.getKey());
                    result.put("orderCount", productOrders.size());
                    result.put("totalUnits", units);
                    result.put("totalSales", sales);

                    return result;
                })
                .toList();
    }

    // Customer-specific report
    public Map<String, Object> getCustomerReport(String customerId) {

        List<Order> orders =
                orderRepository.findByCustomerId(customerId);

        int totalUnits = orders.stream()
                .mapToInt(order -> order.getQuantity() == null
                        ? 0 : order.getQuantity())
                .sum();

        BigDecimal totalSales = orders.stream()
                .map(this::calculateOrderValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> report = new LinkedHashMap<>();

        report.put("customerId", customerId);
        report.put("totalOrders", orders.size());
        report.put("totalUnits", totalUnits);
        report.put("totalSales", totalSales);
        report.put("orders", orders);

        return report;
    }

    // Calculate quantity multiplied by unit price
    private BigDecimal calculateOrderValue(Order order) {

        if (order.getQuantity() == null
                || order.getPrice() == null) {
            return BigDecimal.ZERO;
        }

        return order.getPrice().multiply(
                BigDecimal.valueOf(order.getQuantity())
        );
    }
}
