public class SavingsAccount extends BankAccount {
    private double interestRate; // Taux d'intérêt spécifique à l'épargne

    public SavingsAccount(String account, double balance, double interestRate) {
        super(account, balance); // Appel du constructeur de BankAccount
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}