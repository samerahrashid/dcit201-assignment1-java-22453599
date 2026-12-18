// Name: Samerah Rashid
// Student ID: 22453599
// Question 1: Encapsulation (Mobile Money Wallet)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Valid deposit (2000): " + wallet1.deposit(2000));
        System.out.println("Invalid deposit (-50): " + wallet1.deposit(-50));

        System.out.println("\n--- Withdrawals ---");
        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(100, "0000"));
        System.out.println("Successful withdrawal (500): " + wallet1.withdraw(500, "1234"));
        System.out.println("Withdrawal larger than balance (5000): " + wallet1.withdraw(5000, "1234"));

        System.out.println("\n--- Transfer ---");
        System.out.println("Transfer 300 from Ama to Kwame: " + wallet1.transfer(wallet2, 300, "1234"));

        System.out.println("\n--- Daily Limit Test ---");
        wallet1.deposit(6000);
        System.out.println("Withdrawal breaking daily limit (4500): " + wallet1.withdraw(4500, "1234"));

        System.out.println("\n--- PIN Change ---");
        System.out.println("Change PIN (1234 -> 5678): " + wallet1.changePin("1234", "5678"));
        System.out.println("Withdraw with new PIN (5678): " + wallet1.withdraw(100, "5678"));

        System.out.println("\n--- Invalid Phone Number ---");
        try {
            MoMoWallet badWallet = new MoMoWallet("Kofi", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        System.out.println("\n--- Final Wallets ---");
        System.out.println(wallet1 + " | Transactions: " + wallet1.getTransactionCount());
        System.out.println(wallet2 + " | Transactions: " + wallet2.getTransactionCount());
    }
}
