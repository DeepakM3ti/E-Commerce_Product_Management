package jdbc;

import java.util.List;

public class ProductService {

    private final ProductCRD productDAO = new ProductCRD();

    public void viewProducts() {

        while (true) {

            System.out.println();
            System.out.println("================================");
            System.out.println("        PRODUCT CATEGORIES");
            System.out.println("================================");
            System.out.println("1. Electronics");
            System.out.println("2. Daily Use");
            System.out.println("3. Clothing");
            System.out.println("4. Home & Kitchen");
            System.out.println("5. Sports & Fitness");
            System.out.println("6. Books");
            System.out.println("7. View All Products");
            System.out.println("8. Back");
            System.out.println("================================");

            int choice =
                    InputValidation.getInt("Enter choice : ");

            String category = null;

            switch (choice) {

                case 1:
                    category = "Electronics";
                    break;

                case 2:
                    category = "Daily Use";
                    break;

                case 3:
                    category = "Clothing";
                    break;

                case 4:
                    category = "Home & Kitchen";
                    break;

                case 5:
                    category = "Sports & Fitness";
                    break;

                case 6:
                    category = "Books";
                    break;

                case 7:
                    displayProducts(
                            productDAO.getAllProducts()
                    );
                    continue;

                case 8:
                    return;

                default:
                    System.out.println(
                            "Invalid choice. Please re-enter."
                    );
                    continue;
            }

            List<Product> products =
                    productDAO.getProductsByCategory(category);

            displayProducts(products);
        }
    }

    private void displayProducts(List<Product> products) {

        if (products.isEmpty()) {

            System.out.println();
            System.out.println(
                    "No products available in this category."
            );

            return;
        }

        System.out.println();
        System.out.println(
                "=========================================================================="
        );

        System.out.printf(
                "%-5s %-25s %-15s %-12s %-20s%n",
                "ID",
                "PRODUCT",
                "PRICE",
                "STOCK",
                "CATEGORY"
        );

        System.out.println(
                "=========================================================================="
        );

        for (Product product : products) {

            System.out.printf(
                    "%-5d %-25s ₹%-14.2f %-12d %-20s%n",
                    product.getProductId(),
                    product.getProductName(),
                    product.getPrice(),
                    product.getStockQuantity(),
                    product.getCategory()
            );
        }

        System.out.println(
                "=========================================================================="
        );
    }

    public void viewProductDetails() {

        int productId =
                InputValidation.getPositiveInt(
                        "Enter Product ID : "
                );

        Product product =
                productDAO.getProductById(productId);

        if (product == null) {

            System.out.println(
                    "Product not found. Please re-enter."
            );

            return;
        }

        System.out.println();
        System.out.println("========== PRODUCT DETAILS ==========");
        System.out.println(
                "Product ID : " + product.getProductId()
        );
        System.out.println(
                "Product Name : " + product.getProductName()
        );
        System.out.println(
                "Description : " + product.getDescription()
        );
        System.out.println(
                "Price : ₹" + product.getPrice()
        );
        System.out.println(
                "Stock : " + product.getStockQuantity()
        );
        System.out.println(
                "Category : " + product.getCategory()
        );
        System.out.println(
                "====================================="
        );
    }
}