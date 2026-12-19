import java.sql.SQLException;
public class TestAccountDAO {
    public static void main(String[] args) throws SQLException {

        BankAccount acc=new BankAccount(1434557890L,3,"SAVINGS",1000.0,"1243","ACTIVE");
        AccountDAO dao=new AccountDAO();
        try{
            boolean result=dao.insertAccount(acc);
            if(result){
                System.out.println("Account inserted successfully");
            }else{
                System.out.println("Failed to insert account");
            }
        }catch(SQLException e){
            System.out.println("Error Account not created : "+e.getMessage());
        }

        try {
            BankAccount account = dao.getAccountByNumber(1434557890L);

            if (account != null) {
                System.out.println("Account found!");
                System.out.println("Account Number: " + account.getAccountNumber());
                System.out.println("Balance: " + account.getBalance());
                System.out.println("Type: " + account.getAccountType());
                System.out.println("Status: " + account.getStatus());
            } else {
                System.out.println("Account not found.");
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
