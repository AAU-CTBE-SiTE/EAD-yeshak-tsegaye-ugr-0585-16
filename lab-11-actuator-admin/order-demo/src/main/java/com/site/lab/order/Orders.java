package com.site.lab.order;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="orders")
public class Orders {
  @Id private String id;
  private String customerId;
  private String product;
  private Double amount;
  public Orders() {}
  public String getId() {return id;}
  public void setId(String id) {this.id=id;}
  public String getCustomerId() {return customerId;}
  public void setCustomerId(String customerId) {this.customerId=customerId;}
  public String getProduct() {return product;}
  public void setProduct(String product) {this.product=product;}
  public Double getAmount() {return amount;}
  public void setAmount(Double amount) {this.amount=amount;}
}
