package Test.com.example.test.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Test.com.example.test.model.CartItem;
import Test.com.example.test.model.Product;
import Test.com.example.test.model.User;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    List<CartItem> findByUserAndSavedForLater(User user, boolean savedForLater);

    Optional<CartItem> findByUserAndProductAndSavedForLater(User user, Product product, boolean savedForLater);
}
