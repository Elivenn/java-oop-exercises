public class BankAccount {
    private String owner;
    private int balance;
    
    private static int totalAccounts=0;

    public BankAccount(String owner, int balance) {
        this.owner=owner;
        this.balance=balance;
        totalAccounts++;
    }
    
    public void deposit(int amount) throws Exception{
        if(amount<=0){
            throw new Exception("Deposit must be positive");
        }
        this.balance+=amount;
    }
    
    public void withdraw(int amount) throws Exception{
        if(amount>this.balance){
            throw new Exception("Insufficient balance");
        }
        this.balance-=amount;
    }
    
    public void transfer(BankAccount target, int amount) throws Exception{
       
        this.withdraw(amount);
        target.deposit(amount);
    }
    
    public static int getTotalAccounts(){
        return totalAccounts;
    }
    
    public String toString(){
        return this.owner + ": " + this.balance;
    }
    
    
}
