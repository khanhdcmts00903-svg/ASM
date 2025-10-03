package poly.edu.service;

import org.springframework.stereotype.Service;

import poly.edu.model.Category;
import poly.edu.model.Product;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MockProductService {

    private final List<Product> mockProducts = Arrays.asList(
        new Product(1, "Laptop XYZ", 1500.0, "/images/p1.jpg", "Laptop mạnh mẽ cho công việc và giải trí."),
        new Product(2, "Điện thoại ABC", 800.0, "/images/p2.jpg", "Điện thoại thông minh với camera tuyệt vời."),
        new Product(3, "Bàn phím cơ", 150.0, "/images/p3.jpg", "Trải nghiệm gõ phím tuyệt vời."),
        new Product(4, "Chuột gaming", 50.0, "/images/p4.jpg", "Chuột có độ phản hồi cao.")
    );

    private final List<Category> mockCategories = Arrays.asList(
        new Category(1, "Thiết bị điện tử"),
        new Category(2, "Phụ kiện máy tính"),
        new Category(3, "Đồ gia dụng")
    );

    // Lấy tất cả sản phẩm (cho trang chủ)
    public List<Product> findAllProducts() {
        return mockProducts;
    }
    
    public List<Category> findAllCategories() { // <--- PHƯƠNG THỨC MỚI
        return mockCategories;
    }

    // Lấy sản phẩm theo Category ID (giả lập: ví dụ, Category 1 có id 1 và 2)
    public List<Product> findByCategoryId(int categoryId) {
        // Đây chỉ là logic giả lập: giả sử category 1 là Product 1, 2
        if (categoryId == 1) {
            return Arrays.asList(mockProducts.get(0), mockProducts.get(1));
        } else if (categoryId == 2) {
            return Arrays.asList(mockProducts.get(2), mockProducts.get(3));
        }
        return List.of();
    }

    // Lấy chi tiết sản phẩm theo ID
    public Product findProductById(int id) {
        return mockProducts.stream()
            .filter(p -> p.getId() == id)
            .findFirst()
            .orElse(null);
    }
    
    // Lấy Category theo ID
    public Category findCategoryById(int id) {
        return mockCategories.stream()
            .filter(c -> c.getId() == id)
            .findFirst()
            .orElse(new Category(0, "Danh mục không xác định"));
    }
}