import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAO {
    public boolean insertAccount(BankAccount a) throws SQLException {
        String insert = "insert into accounts(account_number,customer_id,account_type,balance,pin,status) values(?,?,?,?,?,?)";
        try (Connection con = DBconnection.getconnection();PreparedStatement pstmt = con.prepareStatement(insert)) {
            pstmt.setLong(1, a.getAccountNumber());
            pstmt.setInt(2, a.getCustomerId());
            pstmt.setString(3, a.getAccountType());
            pstmt.setDouble(4, a.getBalance());
            pstmt.setString(5, a.getPin());
            pstmt.setString(6, a.getStatus());
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public BankAccount getAccountByNumber(long accountNumber) throws SQLException {
        String query = "SELECT * FROM accounts WHERE account_number = ?";
        try (Connection con = DBconnection.getconnection();
            PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setLong(1, accountNumber);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new BankAccount(
                        rs.getLong("account_number"),
                        rs.getInt("customer_id"),
                        rs.getString("account_type"),
                        rs.getDouble("balance"),
                        rs.getString("pin"),
                        rs.getString("status")
                    );
                }
                return null;
            }
        }
    }

    public boolean updateBalance(long accountNumber,double balance) throws SQLException{
        String update="update accounts set balance=? where account_number=?";
        try(Connection con=DBconnection.getconnection();PreparedStatement pstmt=con.prepareStatement(update)){
            pstmt.setDouble(1,balance);
            pstmt.setLong(2,accountNumber);
            int rowsAffected=pstmt.executeUpdate();
            return rowsAffected==1;
        }
    }
}
