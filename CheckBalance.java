import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

public class CheckBalance {

    public static void check(int accNo) {
        try {
            Connection con = DBConnection.getConnection();
            CallableStatement cs =
                    con.prepareCall("{call check_balance(?)}");

            cs.setInt(1, accNo);
            ResultSet rs = cs.executeQuery();

            if (rs.next()) {
                System.out.println("Account No : " + rs.getInt("acc_no"));
                System.out.println("Name       : " + rs.getString("name"));
                System.out.println("Balance    : " + rs.getDouble("balance"));
            } else {
                System.out.println("❌ Account Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
