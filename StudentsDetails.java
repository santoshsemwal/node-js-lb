import java.sql.*;
import java.util.*;

class StudentsDetails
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

        System.out.println(
                "\n\nStudent Details:"
        );

        System.out.println(
                "----------------------"
        );

        // Execute Select Query
        ResultSet rs =
                st.executeQuery(
                        "SELECT * FROM students"
                );

        // Display Records
        while(rs.next())
        {
            System.out.println(
                    "Roll No:     " +
                    rs.getInt(1)
            );

            System.out.println(
                    "First Name:  " +
                    rs.getString(2)
            );

            System.out.println(
                    "Last Name :  " +
                    rs.getString(3)
            );

            System.out.println(
                    "----------------------"
            );
        }

        // Close ResultSet
        rs.close();

        // Close Statement
        st.close();

        // Close Connection
        con.close();
    }
}