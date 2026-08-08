package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminOrderCRD {

    public static void viewOrders() {

        String sql = """
                SELECT o.order_id,
                       c.customer_name,
                       c.email,
                       c.phone,
                       o.order_date,
                       o.total_amount,
                       o.status
                FROM orders o
                JOIN customers c
                ON o.customer_id = c.customer_id
                ORDER BY o.order_id DESC
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            boolean found = false;

            System.out.println();
            System.out.println(
                    "=========================================================================================="
            );

            System.out.printf(
                    "%-8s %-20s %-25s %-15s %-12s %-15s%n",
                    "ORDER ID",
                    "CUSTOMER",
                    "ORDER DATE",
                    "TOTAL",
                    "STATUS",
                    "PHONE"
            );

            System.out.println(
                    "=========================================================================================="
            );

            while (rs.next()) {

                found = true;

                System.out.printf(
                        "%-8d %-20s %-25s ₹%-11.2f %-15s %-15s%n",
                        rs.getInt("order_id"),
                        rs.getString("customer_name"),
                        rs.getTimestamp("order_date"),
                        rs.getDouble("total_amount"),
                        rs.getString("status"),
                        rs.getString("phone")
                );
            }

            System.out.println(
                    "=========================================================================================="
            );

            if (!found) {

                System.out.println(
                        "No orders found."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "View orders error : " +
                    e.getMessage()
            );
        }
    }

    public static void updateOrderStatus() {

        int orderId =
                InputValidation.getPositiveInt(
                        "Enter Order ID : "
                );

        String checkSql = """
                SELECT order_id, status
                FROM orders
                WHERE order_id = ?
                """;

        try (
                Connection con =
                        DBConnection.getConnection();
                PreparedStatement checkPs =
                        con.prepareStatement(checkSql)
        ) {

            checkPs.setInt(1, orderId);

            ResultSet rs =
                    checkPs.executeQuery();

            if (!rs.next()) {

                System.out.println(
                        "Order not found. Please re-enter."
                );

                return;
            }

            System.out.println();
            System.out.println(
                    "Current Status : " +
                    rs.getString("status")
            );

        } catch (Exception e) {

            System.out.println(
                    "Order search error : " +
                    e.getMessage()
            );

            return;
        }

        System.out.println();
        System.out.println(
                "================================"
        );
        System.out.println(
                "       ORDER STATUS"
        );
        System.out.println(
                "================================"
        );
        System.out.println("1. PLACED");
        System.out.println("2. CONFIRMED");
        System.out.println("3. SHIPPED");
        System.out.println("4. OUT FOR DELIVERY");
        System.out.println("5. DELIVERED");
        System.out.println("6. CANCELLED");
        System.out.println(
                "================================"
        );

        int choice =
                InputValidation.getInt(
                        "Enter status choice : "
                );

        String status;

        switch (choice) {

            case 1:
                status = "PLACED";
                break;

            case 2:
                status = "CONFIRMED";
                break;

            case 3:
                status = "SHIPPED";
                break;

            case 4:
                status = "OUT FOR DELIVERY";
                break;

            case 5:
                status = "DELIVERED";
                break;

            case 6:
                status = "CANCELLED";
                break;

            default:

                System.out.println(
                        "Invalid choice. Please re-enter."
                );

                return;
        }

        String updateSql = """
                UPDATE orders
                SET status = ?
                WHERE order_id = ?
                """;

        try (
                Connection con =
                        DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(updateSql)
        ) {

            ps.setString(1, status);
            ps.setInt(2, orderId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println();
                System.out.println(
                        "Order status updated successfully."
                );

                System.out.println(
                        "Order ID : " +
                        orderId
                );

                System.out.println(
                        "New Status : " +
                        status
                );

            } else {

                System.out.println(
                        "Order status was not updated."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Update order status error : " +
                    e.getMessage()
            );
        }
    }
}