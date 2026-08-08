package jdbc;

public class CustomerMenu {

    private final ProductService productService =
            new ProductService();

    private final ShoppingCart shoppingCart =
            new ShoppingCart();

    public void start(Customer customer) {

        if (customer == null) {
            return;
        }

        while (true) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("            CUSTOMER MENU");
            System.out.println("========================================");

            System.out.println(
                    "Welcome, " + customer.getCustomerName()
            );

            System.out.println("========================================");
            System.out.println("1. View Products");
            System.out.println("2. Shopping Cart");
            System.out.println("3. Place Order");
            System.out.println("4. Order Tracking");
            System.out.println("5. My Orders");
            System.out.println("6. Logout");
            System.out.println("========================================");

            int choice =
                    InputValidation.getInt(
                            "Enter choice : "
                    );

            switch (choice) {

                case 1:

                    productService.viewProducts();

                    break;

                case 2:

                    shoppingCart.start(
                            customer.getCustomerId()
                    );

                    break;

                case 3:

                    OrderService.placeOrder(
                            customer.getCustomerId(),
                            shoppingCart
                    );

                    break;

                case 4:

                    OrderTrackingCRD.trackOrder(
                            customer.getCustomerId()
                    );

                    break;

                case 5:

                    OrderTrackingCRD.viewMyOrders(
                            customer.getCustomerId()
                    );

                    break;

                case 6:

                    System.out.println();
                    System.out.println(
                            "Logged out successfully."
                    );

                    return;

                default:

                    System.out.println();
                    System.out.println(
                            "Invalid choice. Please re-enter."
                    );
            }
        }
    }
}