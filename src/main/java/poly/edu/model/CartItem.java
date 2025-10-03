// src/main/java/poly/edu/model/CartItem.java
package poly.edu.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    private Product product;
    private int quantity;
    
    // Phương thức tính tổng tiền cho item này
    public double getAmount() {
        return product.getPrice() * quantity;
    }
}