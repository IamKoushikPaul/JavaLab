class Account {
    private double balance;            // accessible only inside Account
    protected String accountNumber;    // accessible in subclasses

    Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends Account {
    SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    void show() {
        System.out.println("Account Number (protected): " + accountNumber); // OK
        // System.out.println(balance);  // ERROR: balance has private access in Account
        System.out.println("Balance (via getter): " + getBalance());        // OK
    }
}

public class Task4 {
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount("AC-1001", 5000);
        s.show();
    }
}

/*
Result:
- protected accountNumber -> accessible directly in the subclass.
- private balance         -> NOT accessible directly; use the public getter.
*/