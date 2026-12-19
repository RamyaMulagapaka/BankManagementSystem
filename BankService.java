import java.sql.SQLException;
public class BankService {
    private AccountDAO accountDAO=new AccountDAO();
    public boolean withdraw(long accountNumber,double amount) throws SQLException{
        if(amount<=0){
            System.out.println("Withdrawal amount must be greater than zero.");
            return false;
        }
        BankAccount account = accountDAO.getAccountByNumber(accountNumber);
        if(account==null){
            System.out.println("Account not found.");
            return false;
        }
        if (!account.getStatus().equalsIgnoreCase("ACTIVE")) {
            System.out.println("Account is blocked.");
            return false;
        }
        double balance=account.getBalance();
        if(balance<amount){
            System.out.println("Insufficient balance.");
            return false;
        }
        balance-=amount;
        return accountDAO.updateBalance(accountNumber,balance);
    }
    public boolean deposit(long accountNumber,double amount) throws SQLException{
        if(amount<=0){
            System.out.println("Deposit amount must be greater than zero.");
            return false;
        }
        BankAccount account = accountDAO.getAccountByNumber(accountNumber);
        if(account==null){
            System.out.println("Account not found.");
            return false;
        }
        if (!account.getStatus().equalsIgnoreCase("ACTIVE")) {
            System.out.println("Account is blocked.");
            return false;
        }
        double balance=account.getBalance();
        balance+=amount;
        return accountDAO.updateBalance(accountNumber,balance);
    }
}
