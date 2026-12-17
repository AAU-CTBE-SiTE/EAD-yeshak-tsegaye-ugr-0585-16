package com.site.lab.order;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.net.URI;
import java.util.List;
@RestController
@RequestMapping("/api/orders")
public class OrderController {
  private final OrderService service;
  public OrderController(OrderService service){this.service=service;}
  @GetMapping("/allorders") public List<Orders> all(){return service.getAllOrders();}
  @GetMapping("/customer/{customerId}") public List<Orders> byCustomer(@PathVariable String customerId){return service.getOrdersByCustomerId(customerId);}
  @GetMapping("/{id}") public Orders byId(@PathVariable String id){return service.getOrderById(id);}
  @PostMapping public ResponseEntity<Orders> create(@RequestBody Orders order){
    order.setId(null); Orders saved=service.saveOrder(order);
    return ResponseEntity.created(URI.create("/api/orders/"+saved.getId())).body(saved);
  }
  @PutMapping("/{id}") public Orders update(@PathVariable String id,@RequestBody Orders order){return service.updateOrder(id,order);}
  @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable String id){service.deleteOrder(id);return ResponseEntity.noContent().build();}
}
