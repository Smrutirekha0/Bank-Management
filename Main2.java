import java.util.Scanner;

public class Main2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Delete Account");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    sc.nextLine(); // clear input buffer
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();

                    CreateAccount.create(name, bal);
                    break;

                case 2:
                    System.out.print("Enter Account No: ");
                    int accNo1 = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depAmt = sc.nextDouble();

                    DepositMoney.deposit(accNo1, depAmt);
                    break;

                case 3:
                    System.out.print("Enter Account No: ");
                    int accNo2 = sc.nextInt();

                    System.out.print("Enter Withdraw Amount: ");
                    double withAmt = sc.nextDouble();

                    WithDrawMoney.withDraw(accNo2, withAmt);
                    break;

                case 4:
                    System.out.print("Enter Account No: ");
                    int accNo3 = sc.nextInt();

                    CheckBalance.check(accNo3);
                    break;

                case 5:
                    System.out.print("Enter Account No: ");
                    int accNo4 = sc.nextInt();

                    DeleteAccount.delete(accNo4);
                    break;

                case 6:
                    System.out.println("🙏 Thank you for using Bank Management System");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice, please try again");
            }
        }
    }
}
