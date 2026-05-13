import java.sql.*;
import java.util.*;

class StudentDeleteApplication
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

        // Scanner Object
        Scanner sc = new Scanner(System.in);

        // Input Roll Number
        System.out.println(
                "ENTER STUDENT NUMBER"
        );

        int rno = sc.nextInt();

        // Delete Query
        int c = st.executeUpdate(
                "DELETE FROM students " +
                "WHERE Roll_No = " + rno
        );

        // Check Result
        if(c == 0)
        {
            System.out.println(
                    "Student data does not exist"
            );
        }
        else
        {
            System.out.println(
                    "Student data deleted successfully"
            );
        }

        // Close Statement
        st.close();

        // Close Connection
        con.close();
    }
}