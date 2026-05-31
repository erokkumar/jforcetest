package Test.com.example.test.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import Test.com.example.test.model.OrderItem;
import Test.com.example.test.model.Product;
import Test.com.example.test.model.User;
import Test.com.example.test.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<OrderItem> getOrders(User user) {
        return orderRepository.findByUserOrderByOrderDateDesc(user);
    }

    public OrderItem placeOrder(User user, Product product, int quantity) {
        OrderItem order = new OrderItem();
        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(quantity);
        order.setOrderDate(LocalDate.now());
        order.setStatus("Processing");
        return orderRepository.save(order);
    }
}
