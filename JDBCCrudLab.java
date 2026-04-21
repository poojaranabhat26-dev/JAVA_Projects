import java.sql.*;

public class JDBCCrudLab {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college_db";
        String user = "root";
        String pass = "password";

        try {
            // 1. Establish Connection
            Connection con = DriverManager.getConnection(url, user, pass);
            Statement stmt = con.createStatement();

            // 2. CREATE (Insert)
            stmt.executeUpdate("INSERT INTO students (id, name) VALUES (101, 'Sanjay')");
            System.out.println("Record Inserted.");

            // 3. READ (Select)
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + " | Name: " + rs.getString("name"));
            }

            // 4. UPDATE
            stmt.executeUpdate("UPDATE students SET name = 'Sanjay Gupta' WHERE id = 101");
            System.out.println("Record Updated.");

            // 5. DELETE
            stmt.executeUpdate("DELETE FROM students WHERE id = 101");
            System.out.println("Record Deleted.");

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
