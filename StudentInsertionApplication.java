import java.sql.*;

class StudentInsertionApplication
{
    public static void main(String[] args)
            throws ClassNotFoundException, SQLException
    {

        // Database URL
        String url =
                "jdbc:mysql://localhost:3306/vjit";

        // MySQL Username
        String username = "root";

        // MySQL Password
        String password = "vjit";

        // Load JDBC Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Establish Connection
        Connection con =
                DriverManager.getConnection(
                        url,
                        username,
                        password
                );

        System.out.println(
                "Connection Established Successfully"
        );

        // Create Statement
        Statement st =
                con.createStatement();

        // Insert Query
        int c = st.executeUpdate(
                "INSERT INTO students VALUES" +
                "(6703,'Rahul','HYD',20)"
        );

        // Display Result
        System.out.println(
                c + "\t Student Record Inserted Successfully"
        );

        // Close Statement
        st.close();

        // Close Connection
        con.close();
    }
}