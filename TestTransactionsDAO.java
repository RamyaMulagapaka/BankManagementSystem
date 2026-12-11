import java.sql.SQLException;
public class TestTransactionsDAO {
    public static void main(String[] args){
        Transaction t=new Transaction(1234557890L,"DEPOSIT",500.0,java.time.LocalDateTime.now());
        TransactionDAO dao=new TransactionDAO();
        try{
            boolean result=dao.insertTransactions(t);
            if(result){
                System.out.println("Transaction inserted successfully");
            }else{
                System.out.println("Failed to insert transaction");
            }
        }catch(SQLException e){
            System.out.println("Error Transaction not created : "+e.getMessage());
        }
    }
}
