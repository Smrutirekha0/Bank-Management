import java.sql.CallableStatement;
import java.sql.Connection;

public class CreateAccount {

    public static void create(String name, double balance) {
        try {
            Connection con = DBConnection.getConnection();
            CallableStatement cs =
                    con.prepareCall("{call create_account(?,?)}");

            cs.setString(1, name);
            cs.setDouble(2, balance);
            cs.execute();

            System.out.println("✅ Account Created Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

