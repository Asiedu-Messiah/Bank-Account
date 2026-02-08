public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC-1001", "Ama Mensah", 500.0, "Savings", true);

        account.deposit(150.0);
        account.withdraw(200.0);

        boolean closed = account.closeAccount();
        System.out.println("Closed after withdrawals? " + closed);

        account.withdraw(450.0);
        account.withdraw(0.0);
        account.withdraw(200.0);
        account.withdraw(250.0);

        closed = account.closeAccount();
        System.out.println("Closed after clearing balance? " + closed);
        System.out.println("Final balance: " + account.getBalance());
    }
}
