public class WalletTest {
    // Name: BENJAMIN BENNIN
// Student ID: 22484744
// Question 1: Encapsulation



        public static void main(String[] args) {


            MoMoWallet wallet1 = new MoMoWallet(
                    "Veronica Bennin", "0205756026", "1020");

            MoMoWallet wallet2 = new MoMoWallet(
                    "Esther Amoh", "0595108222", "1860");

            System.out.println("INITIAL WALLETS");
            System.out.println(wallet1);
            System.out.println(wallet2);


            System.out.println("Valid deposit: "
                    + wallet1.deposit(9000));


            System.out.println("Invalid deposit: "
                    + wallet1.deposit(-78));


            System.out.println("Wrong PIN withdrawal: "
                    + wallet1.withdraw(3848, "1111"));


            System.out.println("Successful withdrawal: "
                    + wallet1.withdraw(893, "1020"));


            System.out.println("Successful transfer: "
                    + wallet1.transfer(wallet2, 456, "1020"));


            System.out.println("Withdrawal above balance: "
                    + wallet1.withdraw(89893, "1020"));


            System.out.println("Withdrawal above daily limit: "
                    + wallet1.withdraw(6744, "1020"));


            System.out.println("PIN change: "
                    + wallet1.changePin("1020", "2002"));


            try {
                MoMoWallet wallet3 = new MoMoWallet(
                        "Invalid Customer", "123456789", "1234");

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid phone number caught: "
                        + e.getMessage());
            }


            System.out.println("FINAL WALLETS");
            System.out.println(wallet1);
            System.out.println(wallet2);

            System.out.println("Veronica's transactions: "
                    + wallet1.getTransactionCount());

            System.out.println("Esther's transactions: "
                    + wallet2.getTransactionCount());
        }
    }

