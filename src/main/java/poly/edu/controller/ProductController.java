package poly.edu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import poly.edu.model.Category;
import poly.edu.model.Product;
import poly.edu.service.MockProductService;

@Controller
public class ProductController {

    @Autowired
    private MockProductService mockService; // Sử dụng Service Tạm thời

    // 1. Trang Chủ: @/home/index => home.html
    @GetMapping({"/", "/home", "/home/index"})
    public String homeIndex(Model model) {
        List<Product> products = mockService.findAllProducts();
        List<Category> categories = mockService.findAllCategories();
        
        model.addAttribute("categories", categories);
        model.addAttribute("products", products); // Truyền danh sách sản phẩm
        return "home";
    }

    // 2. Danh Sách Sản Phẩm theo Danh Mục: @/product/list-by-category/{id} => product-list.html
    @GetMapping("/product/list-by-category/{id}")
    public String productListByCategory(@PathVariable("id") Integer categoryId, Model model) {
        List<Product> products = mockService.findByCategoryId(categoryId);
        Category category = mockService.findCategoryById(categoryId);

        model.addAttribute("products", products);
        model.addAttribute("category", category); // Dùng để hiển thị tên danh mục
        return "product-list";
    }

    // 3. Chi Tiết Sản Phẩm: @/product/detail/{id} => product-detail.html
    @GetMapping("/product/detail/{id}")
    public String productDetail(@PathVariable("id") Integer productId, Model model) {
        Product product = mockService.findProductById(productId);

        if (product == null) {
            // Xử lý khi không tìm thấy sản phẩm
            return "redirect:/home"; // Hoặc trả về trang 404
        }
        
        model.addAttribute("product", product);
        return "product-detail";
    }
}