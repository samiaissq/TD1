package EX6;

public class BankAccount {

    private String iban;
    private long balanceInCents;

    // Constructeur
    public BankAccount(String iban, long initialBalanceInCents) {
        if (iban == null || iban.isBlank()) {
            throw new IllegalArgumentException("IBAN invalide.");
        }
        if (initialBalanceInCents < 0) {
            throw new IllegalArgumentException("Le solde initial ne peut pas être négatif.");
        }

        this.iban = iban;
        this.balanceInCents = initialBalanceInCents;
    }

    // Dépôt
    public void deposit(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du dépôt doit être positif.");
        }
        balanceInCents += amount;
    }

    // Retrait
    public void withdraw(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du retrait doit être positif.");
        }
        if (amount > balanceInCents) {
            throw new IllegalArgumentException("Solde insuffisant pour effectuer ce retrait.");
        }
        balanceInCents -= amount;
    }

    // Getter solde en cents
    public long getBalanceInCents() {
        return balanceInCents;
    }

    // Bonus : format "123.45 EUR"
    public String getFormattedBalance() {
        long euros = balanceInCents / 100;
        long cents = balanceInCents % 100;
        return euros + "." + (cents < 10 ? "0" + cents : cents) + " EUR";
    }

    @Override
    public String toString() {
        return "BankAccount{iban='" + iban + "', balance=" + getFormattedBalance() + "}";
    }
}
