public class ChildrensAccount extends SavingsAccount {
    public ChildrensAccount(double balance) {
        super(balance, 0.01);
    }
    @Override
    public void withdraw(double amount) {
        System.out.println("Cannot withdraw from children's account :/");
    }
}
