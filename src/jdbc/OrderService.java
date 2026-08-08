package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

public class OrderService {

    public static void placeOrder(
            int customerId,
            ShoppingCart cart) {

        if (cart == null || cart.isEmpty()) {

            System.out.println();
            System.out.println(
                    "Your shopping cart is empty."
            );

            return;
        }

        List<CartItem> items =
                cart.getCartItems();

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            con.setAutoCommit(false);

            for (CartItem item : items) {

                String stockSql = """
                        SELECT stock_quantity
                        FROM products
                        WHERE product_id = ?
                        FOR UPDATE
                        """;

                try (
                        PreparedStatement ps =
                                con.prepareStatement(stockSql)
                ) {

                    ps.setInt(
                            1,
                            item.getProductId()
                    );

                    ResultSet rs =
                            ps.executeQuery();

                    if (!rs.next()) {

                        System.out.println(
                                "Product not found: " +
                                item.getProductName()
                        );

                        con.rollback();
                        return;
                    }

                    int stock =
                            rs.getInt(
                                    "stock_quantity"
                            );

                    if (item.getQuantity() > stock) {

                        System.out.println();
                        System.out.println(
                                "Insufficient stock for: " +
                                item.getProductName()
                        );

                        System.out.println(
                                "Available stock : " +
                                stock
                        );

                        con.rollback();
                        return;
                    }
                }
            }

            double totalAmount =
                    cart.getGrandTotal();

            String orderSql = """
                    INSERT INTO orders
                    (customer_id, total_amount, status)
                    VALUES (?, ?, ?)
                    """;

            int orderId;

            try (
                    PreparedStatement ps =
                            con.prepareStatement(
                                    orderSql,
                                    Statement.RETURN_GENERATED_KEYS
                            )
            ) {

                ps.setInt(1, customerId);
                ps.setDouble(2, totalAmount);
                ps.setString(3, "PLACED");

                ps.executeUpdate();

                ResultSet keys =
                        ps.getGeneratedKeys();

                if (!keys.next()) {

                    con.rollback();

                    System.out.println(
                            "Unable to create order."
                    );

                    return;
                }

                orderId =
                        keys.getInt(1);
            }

            String itemSql = """
                    INSERT INTO order_items
                    (order_id, product_id, quantity, price)
                    VALUES (?, ?, ?, ?)
                    """;

            try (
                    PreparedStatement ps =
                            con.prepareStatement(itemSql)
            ) {

                for (CartItem item : items) {

                    ps.setInt(
                            1,
                            orderId
                    );

                    ps.setInt(
                            2,
                            item.getProductId()
                    );

                    ps.setInt(
                            3,
                            item.getQuantity()
                    );

                    ps.setDouble(
                            4,
                            item.getPrice()
                    );

                    ps.addBatch();
                }

                ps.executeBatch();
            }

            String stockUpdateSql = """
                    UPDATE products
                    SET stock_quantity =
                        stock_quantity - ?
                    WHERE product_id = ?
                    """;

            try (
                    PreparedStatement ps =
                            con.prepareStatement(
                                    stockUpdateSql
                            )
            ) {

                for (CartItem item : items) {

                    ps.setInt(
                            1,
                            item.getQuantity()
                    );

                    ps.setInt(
                            2,
                            item.getProductId()
                    );

                    ps.addBatch();
                }

                ps.executeBatch();
            }

            con.commit();

            cart.clear();

            System.out.println();
            System.out.println(
                    "========================================"
            );
            System.out.println(
                    "          ORDER PLACED SUCCESSFULLY"
            );
            System.out.println(
                    "========================================"
            );
            System.out.println(
                    "Order ID     : " + orderId
            );

            System.out.printf(
                    "Total Amount : ₹%.2f%n",
                    totalAmount
            );

            System.out.println(
                    "Status       : PLACED"
            );

            System.out.println(
                    "========================================"
            );

        } catch (Exception e) {

            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (Exception rollbackException) {

                System.out.println(
                        "Rollback error : " +
                        rollbackException.getMessage()
                );
            }

            System.out.println(
                    "Order placement failed : " +
                    e.getMessage()
            );

        } finally {

            try {

                if (con != null) {

                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (Exception e) {

                System.out.println(
                        "Connection closing error : " +
                        e.getMessage()
                );
            }
        }
    }
}