import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class TransactionDAO {
    public boolean insertTransactions(Transaction t) throws SQLException{
        String insert="insert into transactions (Account_number, Transaction_type, Amount, Transaction_date) values(?,?,?,?)";
        try{
            Connection con=DBconnection.getconnection();
            PreparedStatement pstmt=con.prepareStatement(insert);
            pstmt.setLong(1, t.getAccountNumber());
            pstmt.setString(2, t.getTransactionType());
            pstmt.setDouble(3, t.getAmount());
            pstmt.setObject(4, t.getTransactionDate());
            int rowsAffected=pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println("Error inserting transaction: " + e.getMessage());
            return false;
        }
    }
}
