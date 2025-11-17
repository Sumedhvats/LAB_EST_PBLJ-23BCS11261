import java.sql.*;

public class JDBCDemo {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String password = "root";

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected Successfully!");

            String insertSQL = "INSERT INTO users(name, email) VALUES(?, ?)";
            pst = con.prepareStatement(insertSQL);
            pst.setString(1, "Sumedh");
            pst.setString(2, "sumedh@example.com");
            pst.executeUpdate();
            System.out.println("Inserted Successfully!");

            String selectSQL = "SELECT id, name, email FROM users";
            pst = con.prepareStatement(selectSQL);
            rs = pst.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("email"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (pst != null) pst.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }
    }
}
