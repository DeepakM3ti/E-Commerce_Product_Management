package jdbc;

public class AdminService {

    public void start() {

        Admin admin = login();

        if (admin == null) {
            return;
        }

        while (true) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("              ADMIN MENU");
            System.out.println("========================================");
            System.out.println(
                    "Welcome, " + admin.getUsername()
            );
            System.out.println("========================================");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. View Orders");
            System.out.println("6. Update Order Status");
            System.out.println("7. View Customers");
            System.out.println("8. Logout");
            System.out.println("========================================");

            int choice =
                    InputValidation.getInt(
                            "Enter choice : "
                    );

            switch (choice) {

                case 1:

                    ProductCRD.addProduct();

                    break;

                case 2:

                    viewAllProducts();

                    break;

                case 3:

                    ProductCRD.updateProduct();

                    break;

                case 4:

                    ProductCRD.deleteProduct();

                    break;

                case 5:

                    AdminOrderCRD.viewOrders();

                    break;

                case 6:

                    AdminOrderCRD.updateOrderStatus();

                    break;
                    
                case 7:

                    CustomerCRD.viewAllCustomers();

                    break;

                case 8:

                    System.out.println();
                    System.out.println(
                            "Admin logged out successfully."
                    );

                    return;

                default:

                    System.out.println(
                            "Invalid choice. Please re-enter."
                    );
            }
        }
    }

    public Admin login() {

        while (true) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("               ADMIN LOGIN");
            System.out.println("========================================");

            String username =
                    InputValidation.getUsername(
                            "Enter Username : "
                    );

            String password =
                    InputValidation.getPassword(
                            "Enter Password : "
                    );

            Admin admin =
                    AdminCRD.login(
                            username,
                            password
                    );

            if (admin != null) {

                System.out.println();
                System.out.println(
                        "Admin login successful."
                );

                return admin;
            }

            System.out.println();
            System.out.println(
                    "Invalid username or password."
            );

            boolean retry =
                    InputValidation.getYesNo(
                            "Try again? (Y/N) : "
                    );

            if (!retry) {

                return null;
            }
        }
    }

    private void viewAllProducts() {

        System.out.println();
        System.out.println(
                "========================================"
        );
        System.out.println(
                "             ALL PRODUCTS"
        );
        System.out.println(
                "========================================"
        );

        java.util.List<Product> products =
                ProductCRD.getAllProducts();

        if (products.isEmpty()) {

            System.out.println(
                    "No products available."
            );

            return;
        }

        System.out.println(
                "================================================================================"
        );

        System.out.printf(
                "%-5s %-25s %-12s %-10s %-20s%n",
                "ID",
                "PRODUCT",
                "PRICE",
                "STOCK",
                "CATEGORY"
        );

        System.out.println(
                "================================================================================"
        );

        for (Product product : products) {

            System.out.printf(
                    "%-5d %-25s ₹%-11.2f %-10d %-20s%n",
                    product.getProductId(),
                    product.getProductName(),
                    product.getPrice(),
                    product.getStockQuantity(),
                    product.getCategory()
            );
        }

        System.out.println(
                "================================================================================"
        );
    }
}