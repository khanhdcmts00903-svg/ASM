// src/main/java/poly/edu/controller/CartController.java
package poly.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import poly.edu.service.CartService;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    // Injection CartService (Session-scoped)
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Hiển thị giỏ hàng
    // URL: /cart
    @GetMapping
    public String viewCart(Model model) {
        model.addAttribute("cartItems", cartService.getItems());
        model.addAttribute("totalAmount", cartService.getAmount());
        return "cart"; // Trả về file cart.html
    }

    // Thêm sản phẩm vào giỏ hàng
    // URL: /cart/add/{id} => cart.html
    @GetMapping("/add/{id}")
    public String add(@PathVariable("id") Integer id) {
        cartService.add(id);
        // Chuyển hướng người dùng về trang giỏ hàng sau khi thêm
        return "redirect:/cart"; 
    }

    // Xóa sản phẩm khỏi giỏ hàng
    // URL: /cart/remove/{id} => cart.html
    @GetMapping("/remove/{id}")
    public String remove(@PathVariable("id") Integer id) {
        cartService.remove(id);
        return "redirect:/cart";
    }

    // Xóa toàn bộ giỏ hàng
    // URL: /cart/clear => cart.html
    @GetMapping("/clear")
    public String clear() {
        cartService.clear();
        return "redirect:/cart";
    }

    // Cập nhật số lượng sản phẩm
    // URL: /cart/update (POST)
    @PostMapping("/update")
    public String update(@RequestParam("id") Integer id, @RequestParam("quantity") int quantity) {
        cartService.update(id, quantity);
        return "redirect:/cart";
    }
}