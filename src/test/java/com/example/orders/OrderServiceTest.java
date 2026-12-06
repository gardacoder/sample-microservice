package com.example.orders;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.springframework.web.server.ResponseStatusException;
class OrderServiceTest {
    private final OrderRepository repository=mock(OrderRepository.class);
    private final OrderService service=new OrderService(repository);
    @Test void calculatesTotalWhenCreatingOrder(){
        when(repository.save(any(CustomerOrder.class))).thenAnswer(i -> i.getArgument(0));
        var order=service.create(new OrderRequest("Notebook",3,new BigDecimal("12.50")));
        assertEquals(new BigDecimal("37.50"),order.getTotal());
        verify(repository).save(any(CustomerOrder.class));
    }
    @Test void missingOrderReturnsNotFound(){
        when(repository.findById(99L)).thenReturn(java.util.Optional.empty());
        assertEquals(404,assertThrows(ResponseStatusException.class,()->service.get(99L)).getStatusCode().value());
    }
}
