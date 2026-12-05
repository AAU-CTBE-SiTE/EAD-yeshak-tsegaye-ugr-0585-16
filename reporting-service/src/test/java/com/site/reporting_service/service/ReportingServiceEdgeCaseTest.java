package com.site.reporting_service.service;

import com.site.reporting_service.model.Order;
import com.site.reporting_service.repository.OrderRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReportingServiceEdgeCaseTest {
    private final OrderRepository repository = mock(OrderRepository.class);
    private final ReportingService service = new ReportingService(repository);

    private Order order(long id, String name, Integer quantity, BigDecimal price) {
        Order o = new Order();
        o.setId(id);
        o.setCustomerId("c1");
        o.setProductName(name);
        o.setQuantity(quantity);
        o.setPrice(price);
        return o;
    }

    @Test void productReportGroupsSalesAndUnits() {
        when(repository.findAll()).thenReturn(List.of(
                order(1, "Laptop", 2, new BigDecimal("100.00")),
                order(2, "Laptop", 1, new BigDecimal("100.00"))));
        List<Map<String, Object>> result = service.getProductReport();
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).get("productName"));
        assertEquals(2, result.get(0).get("orderCount"));
        assertEquals(3L, result.get(0).get("totalUnits"));
        assertEquals(0, new BigDecimal("300.00")
                .compareTo((BigDecimal) result.get(0).get("totalSales")));
    }

    @Test void overviewHandlesNullFields() {
        when(repository.findAll()).thenReturn(List.of(
                order(1, null, null, new BigDecimal("20.00")),
                order(2, "Mouse", 2, null)));
        Map<String, Object> result = service.getOverview();
        assertEquals(2L, result.get("totalOrders"));
        assertEquals(2L, result.get("totalUnits"));
        assertEquals(BigDecimal.ZERO, result.get("totalSales"));
    }

    @Test void missingProductNameIsGroupedAsUnknown() {
        when(repository.findAll()).thenReturn(List.of(order(1, null, 1, BigDecimal.ONE)));
        assertEquals("Unknown", service.getProductReport().get(0).get("productName"));
    }
}
