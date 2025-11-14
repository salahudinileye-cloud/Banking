public class Main {
    public static void main(String[] args) {
        SavingsAccount savingsaccount = new SavingsAccount(1000, 0.02);
        SavingsAccount savingsaccount2 = new SavingsAccount(2000, 0.03);
        ChildrensAccount childrensaccount = new ChildrensAccount(500);

        transfer(savingsaccount,savingsaccount2, 200);
        transfer(savingsaccount,childrensaccount, 100);
        transfer(childrensaccount,savingsaccount, 50);
    }

    public static void transfer(BankAccount from, BankAccount to, double amount) {
        from.withdraw(amount);
        to.deposit(amount);

    }
}
