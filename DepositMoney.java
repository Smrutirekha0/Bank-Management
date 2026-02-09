import java.sql.CallableStatement;
import java.sql.Connection;

public class DepositMoney {

    public static void deposit(int accNo, double amount) {
        try {
            Connection con = DBConnection.getConnection();
            CallableStatement cs =
                    con.prepareCall("{call deposit_money(?,?)}");

            cs.setInt(1, accNo);
            cs.setDouble(2, amount);
            cs.execute();

            System.out.println("💰 Amount Deposited");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

