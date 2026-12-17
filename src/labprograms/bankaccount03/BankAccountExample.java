package labprograms.bankaccount03;
class BankAccount {
    private double balance;

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Negative Balance not allowed");
        }
    }

    public double getBalance() {
        return balance;
    }
}
public class BankAccountExample {
    public static void main(String[] args) {
        BankAccount obj = new BankAccount();
        obj.setBalance(5000);
        System.out.println("Balance:"+obj.getBalance());
        obj.setBalance(-2000);
        System.out.println("Balance:"+obj.getBalance());
    }
}
