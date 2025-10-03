package poly.edu.model;

public class Product {
    private int id;
    private String name;
    private double price;
    private String imageUrl;
    private String description;

    // Constructor (để tạo dữ liệu tạm dễ dàng hơn)
    public Product(int id, String name, double price, String imageUrl, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.imageUrl = imageUrl;
        this.description = description;
    }
    
    // START: Các phương thức Getter và Setter được sinh ra
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    // END: Các phương thức Getter và Setter được sinh ra
}