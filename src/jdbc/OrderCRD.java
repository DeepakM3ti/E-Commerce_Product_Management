package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

public class OrderCRD {

    public static int placeOrder(
            int customerId,
            ShoppingCart shoppingCart) {

        if (shoppingCart == null ||
                shoppingCart.isEmpty()) {

            System.out.println(
                    "Shopping cart is empty."
            );

            return -1;
        }

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            con.setAutoCommit(false);

            List<CartItem> cartItems =
                    shoppingCart.getCartItems();

            double totalAmount =
                    shoppingCart.getGrandTotal();
            
            for (CartItem item : cartItems) {

                String stockSql = """
                        SELECT stock_quantity
                        FROM products
                        WHERE product_id = ?
                        FOR UPDATE
                        """;

                try (
                    PreparedStatement stockPs =
                            con.prepareStatement(stockSql)
                ) {

                    stockPs.setInt(
                            1,
                            item.getProductId()
                    );

                    ResultSet rs =
                            stockPs.executeQuery();

                    if (!rs.next()) {

                        System.out.println(
                                "Product not found. Order cancelled."
                        );

                        con.rollback();

                        return -1;
                    }

                    int availableStock =
                            rs.getInt("stock_quantity");

                    if (item.getQuantity() >
                            availableStock) {

                        System.out.println();

                        System.out.println(
                                "Insufficient stock for : " +
                                item.getProductName()
                        );

                        System.out.println(
                                "Available Stock : " +
                                availableStock
                        );

                        System.out.println(
                                "Requested Quantity : " +
                                item.getQuantity()
                        );

                        System.out.println(
                                "Order cancelled."
                        );

                        con.rollback();

                        return -1;
                    }
                }
            }

            String orderSql = """
                    INSERT INTO orders
                    (customer_id, total_amount, status)
                    VALUES (?, ?, ?)
                    """;

            int orderId;

            try (
                PreparedStatement orderPs =
                        con.prepareStatement(
                                orderSql,
                                Statement.RETURN_GENERATED_KEYS
                        )
            ) {

                orderPs.setInt(
                        1,
                        customerId
                );

                orderPs.setDouble(
                        2,
                        totalAmount
                );

                orderPs.setString(
                        3,
                        "PLACED"
                );

                int rows =
                        orderPs.executeUpdate();

                if (rows == 0) {

                    con.rollback();

                    return -1;
                }

                ResultSet keys =
                        orderPs.getGeneratedKeys();

                if (!keys.next()) {

                    con.rollback();

                    return -1;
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
                PreparedStatement itemPs =
                        con.prepareStatement(itemSql)
            ) {

                for (CartItem item : cartItems) {

                    itemPs.setInt(
                            1,
                            orderId
                    );

                    itemPs.setInt(
                            2,
                            item.getProductId()
                    );

                    itemPs.setInt(
                            3,
                            item.getQuantity()
                    );

                    itemPs.setDouble(
                            4,
                            item.getPrice()
                    );

                    itemPs.addBatch();
                }

                itemPs.executeBatch();
            }

            String stockSql = """
                    UPDATE products
                    SET stock_quantity =
                        stock_quantity - ?
                    WHERE product_id = ?
                    """;

            try (
                PreparedStatement stockPs =
                        con.prepareStatement(stockSql)
            ) {

                for (CartItem item : cartItems) {

                    stockPs.setInt(
                            1,
                            item.getQuantity()
                    );

                    stockPs.setInt(
                            2,
                            item.getProductId()
                    );

                    stockPs.addBatch();
                }

                stockPs.executeBatch();
            }

            con.commit();

            shoppingCart.clearCart();

            System.out.println();
            System.out.println(
                    "Order placed successfully."
            );

            System.out.println(
                    "Order ID : " + orderId
            );

            System.out.printf(
                    "Total Amount : ₹%.2f%n",
                    totalAmount
            );

            System.out.println(
                    "Status : PLACED"
            );

            return orderId;

        } catch (Exception e) {

            if (con != null) {

                try {

                    con.rollback();

                } catch (Exception rollbackError) {

                    System.out.println(
                            "Rollback error : " +
                            rollbackError.getMessage()
                    );
                }
            }

            System.out.println(
                    "Order failed. Transaction rolled back."
            );

            System.out.println(
                    "Order error : " +
                    e.getMessage()
            );

            return -1;

        } finally {

            if (con != null) {

                try {

                    con.setAutoCommit(true);
                    con.close();

                } catch (Exception e) {

                    System.out.println(
                            "Connection closing error : " +
                            e.getMessage()
                    );
                }
            }
        }
    }
}