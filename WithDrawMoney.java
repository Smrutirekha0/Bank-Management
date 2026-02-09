import java.sql.CallableStatement;
import java.sql.Connection;

public class WithDrawMoney {

    public static void withDraw(int accNo, double amount) {
        try {
            Connection con = DBConnection.getConnection();
            CallableStatement cs =
                    con.prepareCall("{call withdraw_money(?,?)}");

            cs.setInt(1, accNo);
            cs.setDouble(2, amount);
            cs.execute();

            System.out.println("💸 Amount Withdrawn");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
