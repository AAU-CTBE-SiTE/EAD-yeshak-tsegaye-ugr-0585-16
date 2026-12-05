package com.site.order_service.service;

import com.site.order_service.model.Order;
import com.site.order_service.repository.OrderRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {
    private final OrderRepository repository = mock(OrderRepository.class);
    private final OrderService service = new OrderService(repository);

    private Order order(Long id) {
        return new Order(id, "customer-1", "Laptop", 2, new BigDecimal("850.00"));
    }

    @Test void createIgnoresClientProvidedId() {
        Order input = order(999L);
        when(repository.save(input)).thenAnswer(call -> call.getArgument(0));
        Order created = service.createOrder(input);
        assertNull(created.getId());
        verify(repository).save(input);
    }

    @Test void getMissingOrderReturnsNull() {
        when(repository.findById(42L)).thenReturn(Optional.empty());
        assertNull(service.getOrderById(42L));
    }

    @Test void getOrdersByCustomerUsesRepositoryFilter() {
        when(repository.findByCustomerId("customer-1")).thenReturn(List.of(order(1L)));
        assertEquals(1, service.getOrdersByCustomerId("customer-1").size());
        verify(repository).findByCustomerId("customer-1");
    }

    @Test void updateMissingOrderDoesNotSave() {
        when(repository.findById(42L)).thenReturn(Optional.empty());
        assertNull(service.updateOrder(42L, order(null)));
        verify(repository, never()).save(any(Order.class));
    }

    @Test void updateExistingOrderChangesFieldsWithoutChangingId() {
        Order old = order(1L);
        Order updated = new Order(null, "customer-2", "Mouse", 3, new BigDecimal("20.00"));
        when(repository.findById(1L)).thenReturn(Optional.of(old));
        when(repository.save(old)).thenAnswer(call -> call.getArgument(0));
        Order result = service.updateOrder(1L, updated);
        assertEquals(1L, result.getId());
        assertEquals("customer-2", result.getCustomerId());
        assertEquals("Mouse", result.getProductName());
        assertEquals(3, result.getQuantity());
        assertEquals(new BigDecimal("20.00"), result.getPrice());
    }

    @Test void deleteOnlyExistingOrder() {
        when(repository.existsById(1L)).thenReturn(true);
        when(repository.existsById(2L)).thenReturn(false);
        service.deleteOrder(1L);
        service.deleteOrder(2L);
        verify(repository).deleteById(1L);
        verify(repository, never()).deleteById(2L);
    }
}
