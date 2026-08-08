package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class CreateTables {

    public static void createTables() {

        String customers = """
                CREATE TABLE IF NOT EXISTS customers (
                    customer_id INT PRIMARY KEY AUTO_INCREMENT,
                    username VARCHAR(50) UNIQUE NOT NULL,
                    password VARCHAR(100) NOT NULL,
                    customer_name VARCHAR(100) NOT NULL,
                    email VARCHAR(100) UNIQUE NOT NULL,
                    phone VARCHAR(13) UNIQUE NOT NULL,
                    address VARCHAR(255) NOT NULL
                )
                """;

        String admins = """
                CREATE TABLE IF NOT EXISTS admins (
                    admin_id INT PRIMARY KEY AUTO_INCREMENT,
                    username VARCHAR(50) UNIQUE NOT NULL,
                    password VARCHAR(100) NOT NULL
                )
                """;

        String products = """
                CREATE TABLE IF NOT EXISTS products (
                    product_id INT PRIMARY KEY AUTO_INCREMENT,
                    product_name VARCHAR(100) NOT NULL,
                    description VARCHAR(255),
                    price DECIMAL(10,2) NOT NULL,
                    stock_quantity INT NOT NULL,
                    category VARCHAR(50) NOT NULL
                )
                """;

        String orders = """
                CREATE TABLE IF NOT EXISTS orders (
                    order_id INT PRIMARY KEY AUTO_INCREMENT,
                    customer_id INT NOT NULL,
                    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    total_amount DECIMAL(10,2) NOT NULL,
                    status VARCHAR(30) DEFAULT 'PLACED',
                    FOREIGN KEY (customer_id)
                    REFERENCES customers(customer_id)
                )
                """;

        String orderItems = """
                CREATE TABLE IF NOT EXISTS order_items (
                    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
                    order_id INT NOT NULL,
                    product_id INT NOT NULL,
                    quantity INT NOT NULL,
                    price DECIMAL(10,2) NOT NULL,
                    FOREIGN KEY (order_id)
                    REFERENCES orders(order_id),
                    FOREIGN KEY (product_id)
                    REFERENCES products(product_id)
                )
                """;

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.executeUpdate(customers);
            System.out.println("Customers table created.");

            st.executeUpdate(admins);
            System.out.println("Admins table created.");

            st.executeUpdate(products);
            System.out.println("Products table created.");

            st.executeUpdate(orders);
            System.out.println("Orders table created.");

            st.executeUpdate(orderItems);
            System.out.println("Order items table created.");

            insertDefaultAdmin(con);

            st.close();
            con.close();

            System.out.println("All tables created successfully.");

        } catch (Exception e) {

            System.out.println("Table creation error: " + e.getMessage());
        }
    }

    private static void insertDefaultAdmin(Connection con) {

        String sql = """
                INSERT INTO admins (username, password)
                SELECT ?, ?
                WHERE NOT EXISTS (
                    SELECT 1
                    FROM admins
                    WHERE username = ?
                )
                """;

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "admin");
            ps.setString(2, "admin123");
            ps.setString(3, "admin");

            ps.executeUpdate();

            ps.close();

            System.out.println("Default admin ready.");

        } catch (Exception e) {

            System.out.println("Admin creation error: " + e.getMessage());
        }
    }
}