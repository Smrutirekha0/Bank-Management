import java.sql.CallableStatement;
import java.sql.Connection;

public class DeleteAccount {

    public static void delete(int accNo) {
        try {
            Connection con = DBConnection.getConnection();
            CallableStatement cs =
                    con.prepareCall("{call delete_account(?)}");

            cs.setInt(1, accNo);
            cs.execute();

            System.out.println("🗑 Account Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
