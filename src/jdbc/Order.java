package jdbc;

import java.sql.Timestamp;

public class Order {

    private int orderId;
    private int customerId;
    private double totalAmount;
    private String status;
    private Timestamp orderDate;

    public Order() {
    }

    public Order(
            int orderId,
            int customerId,
            double totalAmount,
            String status,
            Timestamp orderDate) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderDate = orderDate;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    @Override
    public String toString() {

        return "Order ID : " + orderId +
                "\nCustomer ID : " + customerId +
                "\nTotal Amount : ₹" + totalAmount +
                "\nStatus : " + status +
                "\nOrder Date : " + orderDate;
    }
}