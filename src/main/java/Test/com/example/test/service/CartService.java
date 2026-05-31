package Test.com.example.test.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Test.com.example.test.model.CartItem;
import Test.com.example.test.model.Product;
import Test.com.example.test.model.User;
import Test.com.example.test.repository.CartItemRepository;

@Service
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final OrderService orderService;

    public CartService(CartItemRepository cartItemRepository, OrderService orderService) {
        this.cartItemRepository = cartItemRepository;
        this.orderService = orderService;
    }

    public List<CartItem> getCartItems(User user) {
        return cartItemRepository.findByUserAndSavedForLater(user, false);
    }

    public List<CartItem> getSavedItems(User user) {
        return cartItemRepository.findByUserAndSavedForLater(user, true);
    }

    public void addToCart(User user, Product product) {
        CartItem item = cartItemRepository
                .findByUserAndProductAndSavedForLater(user, product, false)
                .orElse(null);
        if (item == null) {
            item = new CartItem();
            item.setUser(user);
            item.setProduct(product);
            item.setQuantity(1);
            item.setSavedForLater(false);
        } else {
            item.setQuantity(item.getQuantity() + 1);
        }
        cartItemRepository.save(item);
    }

    public void remove(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    public void saveForLater(Long cartItemId) {
        cartItemRepository.findById(cartItemId).ifPresent(item -> {
            item.setSavedForLater(true);
            cartItemRepository.save(item);
        });
    }

    public void moveToCart(Long cartItemId) {
        cartItemRepository.findById(cartItemId).ifPresent(item -> {
            item.setSavedForLater(false);
            cartItemRepository.save(item);
        });
    }

    public double getTotal(User user) {
        return getCartItems(user).stream().mapToDouble(CartItem::getLineTotal).sum();
    }

    @Transactional
    public void checkout(User user) {
        List<CartItem> items = getCartItems(user);
        for (CartItem item : items) {
            orderService.placeOrder(user, item.getProduct(), item.getQuantity());
        }
        cartItemRepository.deleteAll(items);
    }
}
