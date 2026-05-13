import java.sql.*;

class UpdateStudentApplication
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

        // Update Query
        int rows = st.executeUpdate(
                "UPDATE students " +
                "SET First_Name = 'Rahul Dravid' " +
                "WHERE Roll_No = 6703"
        );

        // Display Result
        System.out.println(
                rows + " row modified"
        );

        // Close Statement
        st.close();

        // Close Connection
        con.close();
    }
}