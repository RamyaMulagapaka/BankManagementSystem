import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBconnection{
    private static final String URL = "jdbc:mariadb://localhost:3306/bank_management?sslMode=disable";
    private static final String USER="root";
    private static final String PASSWORD="";
    public static Connection getconnection() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

