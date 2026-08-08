package jdbc;

public class Product {

    private int productId;
    private String productName;
    private String description;
    private double price;
    private int stockQuantity;
    private String category;

    public Product() {
    }

    public Product(
            int productId,
            String productName,
            String description,
            double price,
            int stockQuantity,
            String category) {

        this.productId = productId;
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.category = category;
    }

    public int getProductId() {

        return productId;
    }

    public void setProductId(int productId) {

        this.productId = productId;
    }

    public String getProductName() {

        return productName;
    }

    public void setProductName(String productName) {

        this.productName = productName;
    }

    public String getDescription() {

        return description;
    }

    public void setDescription(String description) {

        this.description = description;
    }

    public double getPrice() {

        return price;
    }

    public void setPrice(double price) {

        this.price = price;
    }

    public int getStockQuantity() {

        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {

        this.stockQuantity = stockQuantity;
    }

    public String getCategory() {

        return category;
    }

    public void setCategory(String category) {

        this.category = category;
    }
}