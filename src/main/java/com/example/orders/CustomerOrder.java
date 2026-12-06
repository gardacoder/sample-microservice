package com.example.orders;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name="customer_orders")
public class CustomerOrder {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String product;
    private int quantity;
    private BigDecimal unitPrice;
    protected CustomerOrder() {}
    public CustomerOrder(OrderRequest request) { update(request); }
    public void update(OrderRequest request) {
        product=request.product(); quantity=request.quantity(); unitPrice=request.unitPrice();
    }
    public Long getId(){return id;}
    public String getProduct(){return product;}
    public int getQuantity(){return quantity;}
    public BigDecimal getUnitPrice(){return unitPrice;}
    public BigDecimal getTotal(){return unitPrice.multiply(BigDecimal.valueOf(quantity));}
}
