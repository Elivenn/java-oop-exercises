public class Main {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("Elif", 500);
        BankAccount a2 = new BankAccount("Can", 100);
        System.out.println("Total accounts: " + BankAccount.getTotalAccounts());
        
        try {
            a1.deposit(200);
            System.out.println("Deposit OK -> " + a1.toString());
        } catch (Exception e) {
            
        }finally{
            System.out.println("Transaction 1 finished");
        }
        
        try {
            a1.withdraw(1000);
        } catch (Exception e) {
            System.out.println("Error: " + e);
        } finally {
            System.out.println("Transaction 2 finished");
        }
        
        try {
            a1.deposit(-50);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction 3 finished");
        }
        
        try {
            a1.transfer(a2, 300);
            System.out.println("Transfer OK: " + a1+ " | " + a2);
        } catch (Exception e) {
        } finally {
            System.out.println("Transaction 4 finished");
        }
        
        try {
            a2.transfer(a1, 1000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction 5 finished");
        }
        
        System.out.println("Final: " + a1 + " | " + a2);
    }
    
}
