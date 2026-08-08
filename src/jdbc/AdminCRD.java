package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminCRD {

    public static Admin login(
            String username,
            String password) {

        String sql = """
                SELECT admin_id,
                       username,
                       password
                FROM admins
                WHERE username = ?
                AND password = ?
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Admin admin = new Admin();

                admin.setAdminId(
                        rs.getInt("admin_id")
                );

                admin.setUsername(
                        rs.getString("username")
                );

                admin.setPassword(
                        rs.getString("password")
                );

                return admin;
            }

        } catch (Exception e) {

            System.out.println(
                    "Admin login error : " + e.getMessage()
            );
        }

        return null;
    }
}