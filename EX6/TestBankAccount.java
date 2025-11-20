package EX6;

public class TestBankAccount {
    public static void main(String[] args) {

        // Création de 3 comptes
        BankAccount account1 = new BankAccount("MA123", 10000); // 100.00 EUR
        BankAccount account2 = new BankAccount("MA456", 5000);  // 50.00 EUR
        BankAccount account3 = new BankAccount("MA789", 0);     // 0.00 EUR

        // Dépôts
        account1.deposit(2500); // +25.00
        account2.deposit(1000); // +10.00

        // Retraits
        account1.withdraw(3000); // -30.00
        account2.withdraw(2000); // -20.00

        // Affichage des comptes
        System.out.println(account1);
        System.out.println(account2);
        System.out.println(account3);
    }
}
