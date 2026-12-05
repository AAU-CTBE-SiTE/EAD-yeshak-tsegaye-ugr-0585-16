package com.site.reporting_service.service;

import com.site.reporting_service.model.Order;
import com.site.reporting_service.repository.OrderRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ReportingServiceTest {

    private final OrderRepository repository = mock(OrderRepository.class);
    private final ReportingService service = new ReportingService(repository);

    private Order order(long id, String customerId, String product, int quantity, String price) {
        Order result = new Order();
        result.setId(id);
        result.setCustomerId(customerId);
        result.setProductName(product);
        result.setQuantity(quantity);
        result.setPrice(new BigDecimal(price));
        return result;
    }

    @Test
    void overviewCalculatesQuantityTimesUnitPrice() {
        when(repository.findAll()).thenReturn(List.of(
                order(1, "c1", "Laptop", 2, "850.00"),
                order(2, "c1", "Mouse", 3, "15.50")));
        Map<String, Object> overview = service.getOverview();
        assertEquals(2L, overview.get("totalOrders"));
        assertEquals(5L, overview.get("totalUnits"));
        assertEquals(0, new BigDecimal("1746.50")
                .compareTo((BigDecimal) overview.get("totalSales")));
    }

    @Test
    void overviewHandlesNoOrders() {
        when(repository.findAll()).thenReturn(List.of());
        Map<String, Object> overview = service.getOverview();
        assertEquals(0L, overview.get("totalOrders"));
        assertEquals(0L, overview.get("totalUnits"));
        assertEquals(BigDecimal.ZERO, overview.get("totalSales"));
    }

    @Test
    void customerReportUsesOnlyMatchingOrders() {
        when(repository.findByCustomerId("c1"))
                .thenReturn(List.of(order(1, "c1", "Laptop", 2, "850.00")));
        Map<String, Object> report = service.getCustomerReport("c1");
        assertEquals("c1", report.get("customerId"));
        assertEquals(1, report.get("totalOrders"));
        assertEquals(2L, report.get("totalUnits"));
        assertEquals(0, new BigDecimal("1700.00")
                .compareTo((BigDecimal) report.get("totalSales")));
    }
}
