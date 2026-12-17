package com.site.lab.order;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
public interface OrderRepo extends MongoRepository<Orders,String> {
  List<Orders> findByCustomerId(String customerId);
}
