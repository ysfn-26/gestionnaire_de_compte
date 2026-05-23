public class COD extends BankAccount {
    private int durationMonths; // Durée de blocage en mois

    public COD(String account, double balance, int durationMonths) {
        super(account, balance); // Appel du constructeur de BankAccount
        this.durationMonths = durationMonths;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
    }
}