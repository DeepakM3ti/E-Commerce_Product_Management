package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductCRD {

    public static boolean addProduct() {

        System.out.println();
        System.out.println("================================");
        System.out.println("          ADD PRODUCT");
        System.out.println("================================");

        String productName =
                InputValidation.getNonEmptyString(
                        "Enter Product Name : "
                );

        String description =
                InputValidation.getNonEmptyString(
                        "Enter Description : "
                );

        double price =
                InputValidation.getPositiveDouble(
                        "Enter Price : "
                );

        int stock =
                InputValidation.getNonNegativeInt(
                        "Enter Stock Quantity : "
                );

        String category =
                getCategory();

        String sql = """
                INSERT INTO products
                (product_name, description, price, stock_quantity, category)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, productName);
            ps.setString(2, description);
            ps.setDouble(3, price);
            ps.setInt(4, stock);
            ps.setString(5, category);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println();
                System.out.println(
                        "Product added successfully."
                );

                return true;
            }

        } catch (Exception e) {

            System.out.println(
                    "Add product error : " +
                    e.getMessage()
            );
        }

        return false;
    }

    public static List<Product> getAllProducts() {

        List<Product> products =
                new ArrayList<>();

        String sql = """
                SELECT product_id,
                       product_name,
                       description,
                       price,
                       stock_quantity,
                       category
                FROM products
                ORDER BY product_id
                """;

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                products.add(
                        createProduct(rs)
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "View products error : " +
                    e.getMessage()
            );
        }

        return products;
    }

    public static List<Product> getProductsByCategory(
            String category) {

        List<Product> products =
                new ArrayList<>();

        String sql = """
                SELECT product_id,
                       product_name,
                       description,
                       price,
                       stock_quantity,
                       category
                FROM products
                WHERE category = ?
                ORDER BY product_id
                """;

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, category);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                products.add(
                        createProduct(rs)
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Category search error : " +
                    e.getMessage()
            );
        }

        return products;
    }

    public static Product getProductById(
            int productId) {

        String sql = """
                SELECT product_id,
                       product_name,
                       description,
                       price,
                       stock_quantity,
                       category
                FROM products
                WHERE product_id = ?
                """;

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, productId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                return createProduct(rs);
            }

        } catch (Exception e) {

            System.out.println(
                    "Product search error : " +
                    e.getMessage()
            );
        }

        return null;
    }

    public static boolean updateProduct() {

        int productId =
                InputValidation.getPositiveInt(
                        "Enter Product ID : "
                );

        Product existingProduct =
                getProductById(productId);

        if (existingProduct == null) {

            System.out.println(
                    "Product not found. Please re-enter."
            );

            return false;
        }

        System.out.println();
        System.out.println(
                "Current Product Details"
        );

        System.out.println(
                "Product Name : " +
                existingProduct.getProductName()
        );

        System.out.println(
                "Description : " +
                existingProduct.getDescription()
        );

        System.out.println(
                "Price : ₹" +
                existingProduct.getPrice()
        );

        System.out.println(
                "Stock : " +
                existingProduct.getStockQuantity()
        );

        System.out.println(
                "Category : " +
                existingProduct.getCategory()
        );

        System.out.println();

        String productName =
                InputValidation.getNonEmptyString(
                        "Enter New Product Name : "
                );

        String description =
                InputValidation.getNonEmptyString(
                        "Enter New Description : "
                );

        double price =
                InputValidation.getPositiveDouble(
                        "Enter New Price : "
                );

        int stock =
                InputValidation.getNonNegativeInt(
                        "Enter New Stock Quantity : "
                );

        String category =
                getCategory();

        String sql = """
                UPDATE products
                SET product_name = ?,
                    description = ?,
                    price = ?,
                    stock_quantity = ?,
                    category = ?
                WHERE product_id = ?
                """;

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, productName);
            ps.setString(2, description);
            ps.setDouble(3, price);
            ps.setInt(4, stock);
            ps.setString(5, category);
            ps.setInt(6, productId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println();
                System.out.println(
                        "Product updated successfully."
                );

                return true;
            }

        } catch (Exception e) {

            System.out.println(
                    "Update product error : " +
                    e.getMessage()
            );
        }

        return false;
    }

    public static boolean deleteProduct() {

        int productId =
                InputValidation.getPositiveInt(
                        "Enter Product ID : "
                );

        Product product =
                getProductById(productId);

        if (product == null) {

            System.out.println(
                    "Product not found. Please re-enter."
            );

            return false;
        }

        System.out.println();
        System.out.println(
                "Product : " +
                product.getProductName()
        );

        boolean confirm =
                InputValidation.getYesNo(
                        "Are you sure you want to delete this product? (Y/N) : "
                );

        if (!confirm) {

            System.out.println(
                    "Delete operation cancelled."
            );

            return false;
        }

        String sql = """
                DELETE FROM products
                WHERE product_id = ?
                """;

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, productId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println();
                System.out.println(
                        "Product deleted successfully."
                );

                return true;
            }

        } catch (Exception e) {

            System.out.println();
            System.out.println(
                    "Product cannot be deleted."
            );

            System.out.println(
                    "Reason : " +
                    e.getMessage()
            );
        }

        return false;
    }

    private static String getCategory() {

        while (true) {

            System.out.println();
            System.out.println(
                    "================================"
            );
            System.out.println(
                    "       PRODUCT CATEGORY"
            );
            System.out.println(
                    "================================"
            );
            System.out.println(
                    "1. Electronics"
            );
            System.out.println(
                    "2. Daily Use"
            );
            System.out.println(
                    "3. Clothing"
            );
            System.out.println(
                    "4. Home & Kitchen"
            );
            System.out.println(
                    "5. Sports & Fitness"
            );
            System.out.println(
                    "6. Books"
            );
            System.out.println(
                    "================================"
            );

            int choice =
                    InputValidation.getInt(
                            "Enter Category : "
                    );

            switch (choice) {

                case 1:
                    return "Electronics";

                case 2:
                    return "Daily Use";

                case 3:
                    return "Clothing";

                case 4:
                    return "Home & Kitchen";

                case 5:
                    return "Sports & Fitness";

                case 6:
                    return "Books";

                default:

                    System.out.println(
                            "Invalid category. Please re-enter."
                    );
            }
        }
    }

    private static Product createProduct(
            ResultSet rs) throws Exception {

        Product product =
                new Product();

        product.setProductId(
                rs.getInt("product_id")
        );

        product.setProductName(
                rs.getString("product_name")
        );

        product.setDescription(
                rs.getString("description")
        );

        product.setPrice(
                rs.getDouble("price")
        );

        product.setStockQuantity(
                rs.getInt("stock_quantity")
        );

        product.setCategory(
                rs.getString("category")
        );

        return product;
    }
}