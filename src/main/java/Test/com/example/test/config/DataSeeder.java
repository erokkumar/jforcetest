package Test.com.example.test.config;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import Test.com.example.test.model.OrderItem;
import Test.com.example.test.model.Product;
import Test.com.example.test.model.User;
import Test.com.example.test.repository.OrderRepository;
import Test.com.example.test.repository.ProductRepository;
import Test.com.example.test.repository.UserRepository;


@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public DataSeeder(ProductRepository productRepository, UserRepository userRepository,
                      OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public void run(String... args) {
        if (productRepository.count() == 0) {
            productRepository.saveAll(List.of(
                    product("Wireless Headphones", "Noise-cancelling over-ear headphones.",
                            "Premium wireless headphones with active noise cancellation, 30-hour battery life, and plush memory-foam ear cushions for all-day comfort.",
                            29.99, "Electronics", true),
                    product("Cotton T-Shirt", "Soft 100% cotton tee.",
                            "A breathable, pre-shrunk 100% cotton t-shirt available in multiple colours. A wardrobe essential that holds its shape wash after wash.",
                            19.99, "Clothing", true),
                    product("Yoga Mat", "Non-slip exercise mat.",
                            "Extra-thick, non-slip yoga mat with a textured surface for grip and a carrying strap for easy transport to the studio.",
                            49.99, "Sports", false),
                    product("Stainless Steel Cookware Set", "10-piece kitchen set.",
                            "A durable 10-piece stainless steel cookware set with heat-resistant handles and tempered glass lids, suitable for all cooktops.",
                            89.99, "Home & Kitchen", false),
                    product("Bluetooth Speaker", "Portable waterproof speaker.",
                            "Compact waterproof Bluetooth speaker delivering rich 360-degree sound, 12-hour playtime, and a rugged design for outdoor use.",
                            39.99, "Electronics", true),
                    product("Running Shoes", "Lightweight performance trainers.",
                            "Lightweight running shoes with responsive cushioning and a breathable knit upper to keep you comfortable mile after mile.",
                            59.99, "Sports", false)));
        }

        User demo = userRepository.findByUsername("demo").orElseGet(() -> {
            User u = new User();
            u.setUsername("demo");
            u.setEmail("demo@example.com");
            u.setPassword("demo123");
            return userRepository.save(u);
        });

        if (orderRepository.findByUserOrderByOrderDateDesc(demo).isEmpty()) {
            List<Product> products = productRepository.findAll();
            if (products.size() >= 2) {
                orderRepository.save(order(demo, products.get(0), LocalDate.of(2024, 8, 1), "Delivered"));
                orderRepository.save(order(demo, products.get(1), LocalDate.of(2024, 7, 15), "Shipped"));
            }
        }
    }

    private Product product(String name, String shortDesc, String desc, double price,
                            String category, boolean onSale) {
        Product p = new Product();
        p.setName(name);
        p.setShortDescription(shortDesc);
        p.setDescription(desc);
        p.setPrice(price);
        p.setCategory(category);
        p.setOnSale(onSale);
        p.setImageUrl("");
        return p;
    }

    private OrderItem order(User user, Product product, LocalDate date, String status) {
        OrderItem o = new OrderItem();
        o.setUser(user);
        o.setProduct(product);
        o.setQuantity(1);
        o.setOrderDate(date);
        o.setStatus(status);
        return o;
    }
}
