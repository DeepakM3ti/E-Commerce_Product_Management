package jdbc;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private final List<CartItem> cartItems =
            new ArrayList<>();

    private final ProductCRD productDAO =
            new ProductCRD();

    public void start(int customerId) {

        while (true) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("             SHOPPING CART");
            System.out.println("========================================");
            System.out.println("1. View Cart");
            System.out.println("2. Add Product");
            System.out.println("3. Update Quantity");
            System.out.println("4. Remove Product");
            System.out.println("5. Clear Cart");
            System.out.println("6. Back");
            System.out.println("========================================");

            int choice =
                    InputValidation.getInt(
                            "Enter choice : "
                    );

            switch (choice) {

                case 1:

                    viewCart();

                    break;

                case 2:

                    addProduct();

                    break;

                case 3:

                    updateQuantity();

                    break;

                case 4:

                    removeProduct();

                    break;

                case 5:

                    clearCart();

                    break;

                case 6:

                    return;

                default:

                    System.out.println(
                            "Invalid choice. Please re-enter."
                    );
            }
        }
    }

    private void addProduct() {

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

        if (product.getStockQuantity() <= 0) {

            System.out.println(
                    "Product is out of stock."
            );

            return;
        }

        int quantity =
                InputValidation.getPositiveInt(
                        "Enter Quantity : "
                );

        if (quantity > product.getStockQuantity()) {

            System.out.println(
                    "Only " +
                    product.getStockQuantity() +
                    " items are available."
            );

            return;
        }

        for (CartItem item : cartItems) {

            if (item.getProductId() == productId) {

                int newQuantity =
                        item.getQuantity() + quantity;

                if (newQuantity >
                        product.getStockQuantity()) {

                    System.out.println(
                            "Requested quantity exceeds available stock."
                    );

                    return;
                }

                item.setQuantity(newQuantity);

                System.out.println(
                        "Product quantity updated in cart."
                );

                return;
            }
        }

        CartItem item =
                new CartItem(
                        product.getProductId(),
                        product.getProductName(),
                        product.getPrice(),
                        quantity
                );

        cartItems.add(item);

        System.out.println(
                "Product added to cart successfully."
        );
    }

    private void viewCart() {

        if (cartItems.isEmpty()) {

            System.out.println();
            System.out.println(
                    "Your shopping cart is empty."
            );

            return;
        }

        System.out.println();
        System.out.println(
                "================================================================================"
        );

        System.out.printf(
                "%-8s %-25s %-12s %-12s %-15s%n",
                "ID",
                "PRODUCT",
                "PRICE",
                "QUANTITY",
                "TOTAL"
        );

        System.out.println(
                "================================================================================"
        );

        double grandTotal = 0;

        for (CartItem item : cartItems) {

            double total =
                    item.getPrice() *
                    item.getQuantity();

            grandTotal += total;

            System.out.printf(
                    "%-8d %-25s ₹%-11.2f %-12d ₹%-14.2f%n",
                    item.getProductId(),
                    item.getProductName(),
                    item.getPrice(),
                    item.getQuantity(),
                    total
            );
        }

        System.out.println(
                "================================================================================"
        );

        System.out.printf(
                "Grand Total : ₹%.2f%n",
                grandTotal
        );

        System.out.println(
                "================================================================================"
        );
    }

    private void updateQuantity() {

        if (cartItems.isEmpty()) {

            System.out.println(
                    "Your shopping cart is empty."
            );

            return;
        }

        viewCart();

        int productId =
                InputValidation.getPositiveInt(
                        "Enter Product ID : "
                );

        CartItem selectedItem = null;

        for (CartItem item : cartItems) {

            if (item.getProductId() == productId) {

                selectedItem = item;
                break;
            }
        }

        if (selectedItem == null) {

            System.out.println(
                    "Product is not present in your cart."
            );

            return;
        }

        Product product =
                productDAO.getProductById(productId);

        if (product == null) {

            System.out.println(
                    "Product no longer exists."
            );

            return;
        }

        int quantity =
                InputValidation.getPositiveInt(
                        "Enter New Quantity : "
                );

        if (quantity >
                product.getStockQuantity()) {

            System.out.println(
                    "Only " +
                    product.getStockQuantity() +
                    " items are available."
            );

            return;
        }

        selectedItem.setQuantity(quantity);

        System.out.println(
                "Cart quantity updated successfully."
        );
    }

    private void removeProduct() {

        if (cartItems.isEmpty()) {

            System.out.println(
                    "Your shopping cart is empty."
            );

            return;
        }

        viewCart();

        int productId =
                InputValidation.getPositiveInt(
                        "Enter Product ID : "
                );

        for (CartItem item : cartItems) {

            if (item.getProductId() == productId) {

                cartItems.remove(item);

                System.out.println(
                        "Product removed from cart."
                );

                return;
            }
        }

        System.out.println(
                "Product is not present in your cart."
        );
    }

    public void clearCart() {

        if (cartItems.isEmpty()) {

            System.out.println(
                    "Your shopping cart is already empty."
            );

            return;
        }

        boolean confirm =
                InputValidation.getYesNo(
                        "Are you sure you want to clear the cart? (Y/N) : "
                );

        if (confirm) {

            cartItems.clear();

            System.out.println(
                    "Shopping cart cleared successfully."
            );
        }
    }

    public List<CartItem> getCartItems() {

        return cartItems;
    }

    public double getGrandTotal() {

        double total = 0;

        for (CartItem item : cartItems) {

            total +=
                    item.getPrice() *
                    item.getQuantity();
        }

        return total;
    }

    public boolean isEmpty() {

        return cartItems.isEmpty();
    }

    public void clear() {

        cartItems.clear();
    }
}