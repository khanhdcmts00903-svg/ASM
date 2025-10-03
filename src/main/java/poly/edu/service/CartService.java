// src/main/java/poly/edu/service/CartService.java
package poly.edu.service;

import poly.edu.model.CartItem;
import poly.edu.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
@SessionScope // Đảm bảo giỏ hàng tồn tại suốt phiên làm việc của người dùng
public class CartService {

    private final MockProductService productService;
    private Map<Integer, CartItem> map = new HashMap<>();

    public CartService(MockProductService productService) {
        this.productService = productService;
    }

    /**
     * Thêm sản phẩm vào giỏ hàng hoặc tăng số lượng nếu đã tồn tại
     * @param id ID của sản phẩm
     */
    public void add(Integer id) {
        Product product = productService.findProductById(id);
        if (product == null) return;

        CartItem item = map.get(id);

        if (item == null) {
            // Chưa có trong giỏ: Thêm mới
            item = new CartItem(product, 1);
            map.put(id, item);
        } else {
            // Đã có: Tăng số lượng
            item.setQuantity(item.getQuantity() + 1);
        }
    }

    /**
     * Xóa sản phẩm khỏi giỏ hàng
     * @param id ID của sản phẩm
     */
    public void remove(Integer id) {
        map.remove(id);
    }

    /**
     * Cập nhật số lượng của sản phẩm
     * @param id ID của sản phẩm
     * @param quantity Số lượng mới
     */
    public CartItem update(Integer id, int quantity) {
        CartItem item = map.get(id);
        if (item != null) {
            item.setQuantity(quantity);
            if (item.getQuantity() <= 0) {
                map.remove(id); // Xóa nếu số lượng bằng 0
            }
        }
        return item;
    }

    /**
     * Xóa tất cả sản phẩm khỏi giỏ hàng
     */
    public void clear() {
        map.clear();
    }

    /**
     * Lấy tất cả các mục trong giỏ hàng
     */
    public Collection<CartItem> getItems() {
        return map.values();
    }

    /**
     * Lấy tổng số lượng sản phẩm khác nhau trong giỏ
     */
    public int getCount() {
        return map.size();
    }

    /**
     * Lấy tổng số lượng (quantity) của tất cả sản phẩm trong giỏ
     */
    public int getTotalQuantity() {
        return map.values().stream().mapToInt(CartItem::getQuantity).sum();
    }

    /**
     * Lấy tổng tiền của giỏ hàng
     */
    public double getAmount() {
        return map.values().stream().mapToDouble(CartItem::getAmount).sum();
    }
}