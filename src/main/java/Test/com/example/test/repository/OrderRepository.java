package Test.com.example.test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Test.com.example.test.model.OrderItem;
import Test.com.example.test.model.User;

@Repository
public interface OrderRepository extends JpaRepository<OrderItem, Long> {

    List<OrderItem> findByUserOrderByOrderDateDesc(User user);
}
