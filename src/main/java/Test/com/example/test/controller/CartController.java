package Test.com.example.test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import Test.com.example.test.model.Product;
import Test.com.example.test.model.User;
import Test.com.example.test.service.CartService;
import Test.com.example.test.service.OrderService;
import Test.com.example.test.service.ProductService;
import Test.com.example.test.service.UserService;
import jakarta.servlet.http.HttpSession;

@Controller
public class CartController {

    private final CartService cartService;
    private final OrderService orderService;
    private final ProductService productService;
    private final UserService userService;

    public CartController(CartService cartService, OrderService orderService,
                          ProductService productService, UserService userService) {
        this.cartService = cartService;
        this.orderService = orderService;
        this.productService = productService;
        this.userService = userService;
    }

    private User currentUser(HttpSession session) {
        Object userId = session.getAttribute("userId");
        if (userId == null) {
            return null;
        }
        return userService.findById((Long) userId);
    }

    @GetMapping("/account")
    public String account(HttpSession session, Model model) {
        User user = currentUser(session);
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("username", user.getUsername());
        model.addAttribute("orders", orderService.getOrders(user));
        model.addAttribute("cartItems", cartService.getCartItems(user));
        model.addAttribute("savedItems", cartService.getSavedItems(user));
        model.addAttribute("total", cartService.getTotal(user));
        return "account";
    }

    @PostMapping("/cart/add/{productId}")
    public String addToCart(@PathVariable Long productId, HttpSession session) {
        User user = currentUser(session);
        if (user == null) {
            return "redirect:/login";
        }
        Product product = productService.findById(productId);
        if (product != null) {
            cartService.addToCart(user, product);
        }
        return "redirect:/account";
    }

    @PostMapping("/cart/remove/{cartItemId}")
    public String remove(@PathVariable Long cartItemId, HttpSession session) {
        if (currentUser(session) == null) {
            return "redirect:/login";
        }
        cartService.remove(cartItemId);
        return "redirect:/account";
    }

    @PostMapping("/cart/save/{cartItemId}")
    public String saveForLater(@PathVariable Long cartItemId, HttpSession session) {
        if (currentUser(session) == null) {
            return "redirect:/login";
        }
        cartService.saveForLater(cartItemId);
        return "redirect:/account";
    }

    @PostMapping("/cart/move/{cartItemId}")
    public String moveToCart(@PathVariable Long cartItemId, HttpSession session) {
        if (currentUser(session) == null) {
            return "redirect:/login";
        }
        cartService.moveToCart(cartItemId);
        return "redirect:/account";
    }

    @PostMapping("/checkout")
    public String checkout(HttpSession session) {
        User user = currentUser(session);
        if (user == null) {
            return "redirect:/login";
        }
        cartService.checkout(user);
        return "redirect:/account";
    }

    @PostMapping("/buy/{productId}")
    public String buyNow(@PathVariable Long productId, HttpSession session) {
        User user = currentUser(session);
        if (user == null) {
            return "redirect:/login";
        }
        Product product = productService.findById(productId);
        if (product != null) {
            orderService.placeOrder(user, product, 1);
        }
        return "redirect:/account";
    }
}
