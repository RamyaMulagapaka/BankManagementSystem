import java.sql.SQLException;

public class TestCustomerDAO {
    public static void main(String[] args) throws SQLException {
        // Customer c1=new Customer(1,"John","9876543210","john@example.com","123 MainSt");
        // customerDAO dao=new customerDAO();
        // try {
        // if(dao.insertCustomer(c1)) {
        // System.out.println("Customer inserted successfully.");
        // }
        // } catch (SQLException e) {
        // System.out.println("Error inserting customer: " + e.getMessage());
        // }
        // try {
        //     Customer retrievedCustomer = dao.getCustomerById(1);
        //     if (retrievedCustomer != null) {
        //         System.out.println("Retrieved Customer: " + retrievedCustomer.getName());
        //     } else {
        //         System.out.println("Customer not found.");
        //     }
        // } catch (SQLException e) {
        //     System.out.println("Error retrieving customer: " + e.getMessage());
        // }
        Customer c2=new Customer(2,"Jane","9876543211","jane@example.com","456 Oak Ave");
        customerDAO dao=new customerDAO();
        try {
        if(dao.insertCustomer(c2)) {
        System.out.println("Customer inserted successfully.");
        }
        } catch (SQLException e) {
        System.out.println("Error inserting customer: " + e.getMessage());
        }
    }
}
