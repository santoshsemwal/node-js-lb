import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

class create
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

        // Load Driver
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

        // SQL Query
        String sql =
                "CREATE TABLE STUDENTS(" +
                "Roll_No INTEGER NOT NULL," +
                "First_Name VARCHAR(255)," +
                "Last_Name VARCHAR(255)," +
                "Age INTEGER," +
                "PRIMARY KEY (Roll_No))";

        // Execute Query
        st.execute(sql);

        System.out.println(
                "Created table in given database..."
        );

        // Close Statement
        st.close();

        // Close Connection
        con.close();

        System.out.println(
                "Connection Closed...."
        );
    }
}