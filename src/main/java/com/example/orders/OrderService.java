package com.example.orders;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
@Service
public class OrderService {
    private final OrderRepository repository;
    public OrderService(OrderRepository repository){this.repository=repository;}
    public List<CustomerOrder> list(){return repository.findAll();}
    public CustomerOrder get(long id){return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));}
    public CustomerOrder create(OrderRequest request){return repository.save(new CustomerOrder(request));}
    @Transactional public CustomerOrder update(long id, OrderRequest request){CustomerOrder order=get(id); order.update(request); return order;}
    @Transactional public void delete(long id){repository.delete(get(id));}
}
