
  // Name: Sarah Donkoh | Student ID: 22460830 | Question: Q1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kojo Boateng", "0209876543", "4321");

        System.out.println("Valid deposit (6000): " + wallet1.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + wallet1.deposit(-50.0));
        System.out.println("Withdraw wrong PIN: " + wallet1.withdraw(200.0, "0000"));
        System.out.println("Valid withdraw (500): " + wallet1.withdraw(500.0, "1234"));
        System.out.println("Transfer to wallet2 (1000): " + wallet1.transfer(wallet2, 1000.0, "1234"));
        System.out.println("Withdraw > balance: " + wallet1.withdraw(99999.0, "1234"));
        System.out.println("Withdraw > daily limit (4000 more): " + wallet1.withdraw(4000.0, "1234"));
        System.out.println("Change PIN (1234 -> 9876): " + wallet1.changePin("1234", "9876"));

        try {
            new MoMoWallet("Invalid User", "1234567890", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}  

