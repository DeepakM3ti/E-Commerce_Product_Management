package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OrderTrackingCRD {

	public static void trackOrder(int customerId) {

	    int orderId =
	            InputValidation.getPositiveInt(
	                    "Enter Order ID : "
	            );

	    String sql = """
	            SELECT
	                o.order_id,
	                o.order_date,
	                o.total_amount,
	                o.status,
	                p.product_name,
	                oi.quantity,
	                oi.price,
	                (oi.quantity * oi.price) AS item_total
	            FROM orders o
	            JOIN order_items oi
	                ON o.order_id = oi.order_id
	            JOIN products p
	                ON oi.product_id = p.product_id
	            WHERE o.order_id = ?
	            AND o.customer_id = ?
	            """;

	    try {

	        Connection con =
	                DBConnection.getConnection();

	        PreparedStatement ps =
	                con.prepareStatement(sql);

	        ps.setInt(1, orderId);
	        ps.setInt(2, customerId);

	        ResultSet rs =
	                ps.executeQuery();

	        boolean found = false;
	        boolean headerPrinted = false;

	        while (rs.next()) {

	            found = true;

	            if (!headerPrinted) {

	                System.out.println();
	                System.out.println(
	                        "================================================================================"
	                );

	                System.out.println(
	                        "                         ORDER TRACKING"
	                );

	                System.out.println(
	                        "================================================================================"
	                );

	                System.out.println(
	                        "Order ID     : " +
	                        rs.getInt("order_id")
	                );

	                System.out.println(
	                        "Order Date   : " +
	                        rs.getTimestamp("order_date")
	                );

	                System.out.println(
	                        "Status       : " +
	                        rs.getString("status")
	                );

	                System.out.println(
	                        "Total Amount : ₹" +
	                        String.format(
	                                "%.2f",
	                                rs.getDouble("total_amount")
	                        )
	                );

	                System.out.println(
	                        "--------------------------------------------------------------------------------"
	                );

	                System.out.printf(
	                        "%-25s %-10s %-15s %-15s%n",
	                        "PRODUCT",
	                        "QUANTITY",
	                        "PRICE",
	                        "ITEM TOTAL"
	                );

	                System.out.println(
	                        "--------------------------------------------------------------------------------"
	                );

	                headerPrinted = true;
	            }

	            System.out.printf(
	                    "%-25s %-10d ₹%-14.2f ₹%-14.2f%n",
	                    rs.getString("product_name"),
	                    rs.getInt("quantity"),
	                    rs.getDouble("price"),
	                    rs.getDouble("item_total")
	            );
	        }

	        if (!found) {

	            System.out.println();
	            System.out.println(
	                    "Order not found."
	            );

	        } else {

	            System.out.println(
	                    "================================================================================"
	            );
	        }

	        rs.close();
	        ps.close();
	        con.close();

	    } catch (Exception e) {

	        System.out.println(
	                "Error tracking order: " +
	                e.getMessage()
	        );
	    }
	}

    public static void viewMyOrders(int customerId) {

        String sql = """
                SELECT
                    o.order_id,
                    o.order_date,
                    p.product_name,
                    oi.quantity,
                    oi.price,
                    (oi.quantity * oi.price) AS item_total,
                    o.total_amount,
                    o.status
                FROM orders o
                JOIN order_items oi
                    ON o.order_id = oi.order_id
                JOIN products p
                    ON oi.product_id = p.product_id
                WHERE o.customer_id = ?
                ORDER BY o.order_id DESC
                """;

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, customerId);

            ResultSet rs =
                    ps.executeQuery();

            boolean found = false;
            int currentOrderId = -1;

            System.out.println();
            System.out.println(
                    "================================================================================"
            );
            System.out.println(
                    "                         MY ORDERS"
            );
            System.out.println(
                    "================================================================================"
            );

            while (rs.next()) {

                found = true;

                int orderId =
                        rs.getInt("order_id");

                if (orderId != currentOrderId) {

                    currentOrderId = orderId;

                    System.out.println();
                    System.out.println(
                            "Order ID      : " + orderId
                    );

                    System.out.println(
                            "Order Date    : " +
                            rs.getTimestamp("order_date")
                    );

                    System.out.println(
                            "Status        : " +
                            rs.getString("status")
                    );

                    System.out.println(
                            "Total Amount  : ₹" +
                            String.format(
                                    "%.2f",
                                    rs.getDouble("total_amount")
                            )
                    );

                    System.out.println(
                            "--------------------------------------------------------------------------------"
                    );

                    System.out.printf(
                            "%-25s %-10s %-15s %-15s%n",
                            "PRODUCT",
                            "QUANTITY",
                            "PRICE",
                            "ITEM TOTAL"
                    );

                    System.out.println(
                            "--------------------------------------------------------------------------------"
                    );
                }

                System.out.printf(
                        "%-25s %-10d ₹%-14.2f ₹%-14.2f%n",
                        rs.getString("product_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getDouble("item_total")
                );
            }

            if (!found) {

                System.out.println();
                System.out.println(
                        "No orders found."
                );
            }

            System.out.println();
            System.out.println(
                    "================================================================================"
            );

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(
                    "Error viewing orders: " +
                    e.getMessage()
            );
        }
    }
    public static void viewOrderDetails(
            int customerId) {

        int orderId =
                InputValidation.getPositiveInt(
                        "Enter Order ID : "
                );

        String sql = """
                SELECT o.order_id,
                       o.order_date,
                       o.total_amount,
                       o.status,
                       p.product_name,
                       oi.quantity,
                       oi.price
                FROM orders o
                JOIN order_items oi
                ON o.order_id = oi.order_id
                JOIN products p
                ON oi.product_id = p.product_id
                WHERE o.order_id = ?
                AND o.customer_id = ?
                ORDER BY oi.order_item_id
                """;

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, orderId);
            ps.setInt(2, customerId);

            ResultSet rs =
                    ps.executeQuery();

            boolean found = false;

            System.out.println();
            System.out.println(
                    "================================================================================"
            );

            System.out.printf(
                    "%-25s %-12s %-15s %-15s%n",
                    "PRODUCT",
                    "QUANTITY",
                    "PRICE",
                    "TOTAL"
            );

            System.out.println(
                    "================================================================================"
            );

            while (rs.next()) {

                found = true;

                double price =
                        rs.getDouble("price");

                int quantity =
                        rs.getInt("quantity");

                double total =
                        price * quantity;

                System.out.printf(
                        "%-25s %-12d ₹%-14.2f ₹%-14.2f%n",
                        rs.getString("product_name"),
                        quantity,
                        price,
                        total
                );

                if (found) {

                    System.out.println();
                    System.out.println(
                            "Order ID : " +
                            rs.getInt("order_id")
                    );

                    System.out.println(
                            "Order Date : " +
                            rs.getTimestamp("order_date")
                    );

                    System.out.println(
                            "Status : " +
                            rs.getString("status")
                    );

                    System.out.printf(
                            "Order Total : ₹%.2f%n",
                            rs.getDouble("total_amount")
                    );
                }
            }

            System.out.println(
                    "================================================================================"
            );

            if (!found) {

                System.out.println(
                        "Order not found."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Order details error : " +
                    e.getMessage()
            );
        }
    }
}