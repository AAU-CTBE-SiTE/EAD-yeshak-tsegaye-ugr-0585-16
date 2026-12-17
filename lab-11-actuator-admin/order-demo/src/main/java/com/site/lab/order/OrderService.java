package com.site.lab.order;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service
public class OrderService {
  private final OrderRepo repo;
  public OrderService(OrderRepo repo) {this.repo=repo;}
  public List<Orders> getAllOrders(){return repo.findAll();}
  public List<Orders> getOrdersByCustomerId(String id){return repo.findByCustomerId(id);}
  public Orders saveOrder(Orders order){return repo.save(order);}
  public Orders updateOrder(String id,Orders order){
    if(!repo.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found");
    order.setId(id); return repo.save(order);
  }
  public Orders getOrderById(String id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));}
  public void deleteOrder(String id){
    if(!repo.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found");
    repo.deleteById(id);
  }
}
