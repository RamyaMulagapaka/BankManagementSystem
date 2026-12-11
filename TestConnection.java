import java.sql.Connection;
import java.sql.SQLException;
public class TestConnection {
    public static void main(String[] args){
        try(Connection con=DBconnection.getconnection()){
            System.out.println("Connection established successfully");
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}
