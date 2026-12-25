//StudentName: FELIX OFFEI
//Student ID: 22441193
//Question 4: Encapsulation


public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 =
                new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("Kofi Mensah", "0559876543", "5678");

        System.out.println("Valid deposit: "
                + wallet1.deposit(6000));

        System.out.println("Invalid deposit: "
                + wallet1.deposit(-200));

        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "9999"));

        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        System.out.println("Transfer: "
                + wallet1.transfer(wallet2, 1000, "1234"));

        System.out.println("Withdrawal above balance: "
                + wallet2.withdraw(10000, "5678"));

        System.out.println("Withdrawal breaking daily limit: "
                + wallet1.withdraw(3500, "1234"));

        System.out.println("Change PIN: "
                + wallet1.changePin("1234", "4321"));

        try {
            MoMoWallet wallet3 =
                    new MoMoWallet("Invalid User", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }

        System.out.println("\nFinal Wallet Details:");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}
