import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class customerDAO{
    public boolean insertCustomer(Customer c) throws SQLException{
        String insert = "INSERT INTO customer (Name, Phone, Email, Address) VALUES (?, ?, ?, ?)";
        try(Connection con=DBconnection.getconnection();
            PreparedStatement ps=con.prepareStatement(insert)){
            ps.setString(1, c.getName());
            ps.setString(2, c.getPhone());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getAddress());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            throw e;
        }
    }
    public Customer getCustomerById(int id) throws SQLException{
        String query="select * from customer where Customer_id=?";
            try(Connection con=DBconnection.getconnection();
            PreparedStatement ps=con.prepareStatement(query)){
            ps.setInt(1,id);
            try(ResultSet rs=ps.executeQuery()){
            if(rs.next()){
                Customer customer=new Customer(
                    rs.getInt("Customer_id"),
                    rs.getString("Name"),
                    rs.getString("Phone"),
                    rs.getString("Email"),
                    rs.getString("Address")
                );
                return customer;
            }
            }
            return null;
        }catch(SQLException e){
            System.out.println("Error retrieving customer: " + e.getMessage());
            throw e;
        }

    }
}