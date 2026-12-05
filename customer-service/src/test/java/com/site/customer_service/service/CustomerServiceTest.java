package com.site.customer_service.service;

import com.site.customer_service.client.OrderClient;
import com.site.customer_service.dto.CustomerOrdersDTO;
import com.site.customer_service.model.Customer;
import com.site.customer_service.repository.CustomerRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomerServiceTest {
    private final CustomerRepository repository = mock(CustomerRepository.class);
    private final OrderClient orderClient = mock(OrderClient.class);
    private final CustomerService service = new CustomerService(repository, orderClient);

    @Test void createIgnoresClientProvidedId() {
        Customer customer = new Customer("fake-id", "Abebe", "a@example.com");
        when(repository.save(customer)).thenAnswer(call -> call.getArgument(0));
        assertNull(service.createCustomer(customer).getId());
        verify(repository).save(customer);
    }

    @Test void missingCustomerIsNull() {
        when(repository.findById("unknown")).thenReturn(Optional.empty());
        assertNull(service.getCustomerById("unknown"));
    }

    @Test void missingCustomerUpdateDoesNotSave() {
        when(repository.findById("unknown")).thenReturn(Optional.empty());
        assertNull(service.updateCustomer("unknown", new Customer(null, "New", "new@example.com")));
        verify(repository, never()).save(any(Customer.class));
    }

    @Test void updateKeepsOriginalId() {
        Customer saved = new Customer("c1", "Old", "old@example.com");
        when(repository.findById("c1")).thenReturn(Optional.of(saved));
        when(repository.save(saved)).thenAnswer(call -> call.getArgument(0));
        Customer result = service.updateCustomer("c1", new Customer("bad-id", "New", "new@example.com"));
        assertEquals("c1", result.getId());
        assertEquals("New", result.getName());
        assertEquals("new@example.com", result.getEmail());
    }

    @Test void missingCustomerDoesNotCallOrderMicroservice() {
        when(repository.findById("missing")).thenReturn(Optional.empty());
        assertNull(service.getCustomerWithOrders("missing"));
        verifyNoInteractions(orderClient);
    }

    @Test void existingCustomerCombinesOrders() {
        Customer customer = new Customer("c1", "Abebe", "a@example.com");
        when(repository.findById("c1")).thenReturn(Optional.of(customer));
        when(orderClient.getOrdersByCustomerId("c1")).thenReturn(List.of());
        CustomerOrdersDTO report = service.getCustomerWithOrders("c1");
        assertSame(customer, report.customer());
        assertEquals(0, report.orders().size());
        verify(orderClient).getOrdersByCustomerId("c1");
    }
}
