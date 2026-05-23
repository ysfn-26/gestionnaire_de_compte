public class Main {
    public static void main(String[] args) {
        System.out.println("--- Initialisation des comptes bancaires ---\n");

        // 1. Création d'une instance pour chacune des 3 classes enfants
        CheckingAccount checking = new CheckingAccount("CH-9876", 1500.0, 500.0);
        SavingsAccount savings = new SavingsAccount("SV-4321", 5000.0, 2.5);
        COD codAccount = new COD("COD-1122", 10000.0, 12);

        // 2. Modification des valeurs (Setters hérités de BankAccount)
        checking.setBalance(1200.0);       // On modifie le solde
        savings.setAccount("SV-4321-MODIF"); // On modifie le numéro de compte

        // 3. Lecture et affichage des attributs (Getters)
        System.out.println("[Checking Account]");
        System.out.println("Numéro (hérité) : " + checking.getAccount());
        System.out.println("Solde (hérité)  : " + checking.getBalance() + " €");
        System.out.println("Découvert max   : " + checking.getLimit() + " €\n");

        System.out.println("[Savings Account]");
        System.out.println("Numéro (hérité) : " + savings.getAccount());
        System.out.println("Solde (hérité)  : " + savings.getBalance() + " €");
        System.out.println("Taux d'intérêt  : " + savings.getInterestRate() + " %\n");

        System.out.println("[COD Account]");
        System.out.println("Numéro (hérité) : " + codAccount.getAccount());
        System.out.println("Solde (hérité)  : " + codAccount.getBalance() + " €");
        System.out.println("Durée du dépôt  : " + codAccount.getDurationMonths() + " mois");
    }
}