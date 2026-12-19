import java.sql.SQLException;
public class TestBankService {
    public static void main(String[] args) throws SQLException {
        BankService bankService=new BankService();
        boolean result=bankService.deposit(1434667890L,500.0);
        if(result){
            System.out.println("Deposit successful");
        }else{
            System.out.println("Deposit failed");
        }

        // result = bankService.deposit(1434557890L, 100.0);
        // if(result){
        //     System.out.println("Deposit successful");
        // }else{
        //     System.out.println("Deposit failed");
        // }
    }
}
