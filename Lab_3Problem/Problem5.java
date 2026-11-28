package Lab_3Problem;

abstract class Loan {
    double loanAmount = 100000;

    abstract double calculateInterest();
}

class HomeLoan extends Loan {
    double calculateInterest() {
        return loanAmount * 8 / 100;
    }
}

class CarLoan extends Loan {
    double calculateInterest() {
        return loanAmount * 10 / 100;
    }
}

class EducationLoan extends Loan {
    double calculateInterest() {
        return loanAmount * 6 / 100;
    }
}

public class Problem5 {
    public static void main(String[] args) {
        Loan l;

        l = new HomeLoan();
        System.out.println("Home Loan");
        System.out.println("Loan Amount: " + l.loanAmount);
        System.out.println("Interest: " + l.calculateInterest() + " BDT");
        System.out.println();

        l = new CarLoan();
        System.out.println("Car Loan");
        System.out.println("Loan Amount: " + l.loanAmount);
        System.out.println("Interest: " + l.calculateInterest() + " BDT");
        System.out.println();

        l = new EducationLoan();
        System.out.println("Education Loan");
        System.out.println("Loan Amount: " + l.loanAmount);
        System.out.println("Interest: " + l.calculateInterest() + " BDT");
    }
}
